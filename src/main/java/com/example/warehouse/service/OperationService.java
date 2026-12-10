package com.example.warehouse.service;

import com.example.warehouse.dto.IssueForm;
import com.example.warehouse.dto.ReturnForm;
import com.example.warehouse.entity.Operation;
import com.example.warehouse.entity.OperationType;
import com.example.warehouse.entity.Product;
import com.example.warehouse.entity.User;
import com.example.warehouse.exception.ArchivedProductException;
import com.example.warehouse.exception.BusinessException;
import com.example.warehouse.exception.InsufficientStockException;
import com.example.warehouse.exception.ResourceNotFoundException;
import com.example.warehouse.repository.OperationRepository;
import com.example.warehouse.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
public class OperationService {

    private static final Logger log = LoggerFactory.getLogger(OperationService.class);

    private final ProductRepository productRepository;
    private final OperationRepository operationRepository;
    private final UserService userService;

    public OperationService(ProductRepository productRepository,
                            OperationRepository operationRepository,
                            UserService userService) {
        this.productRepository = productRepository;
        this.operationRepository = operationRepository;
        this.userService = userService;
    }

    @Transactional
    public Operation issue(Long productId, IssueForm form, String performedByUsername) {
        int requested = requirePositive(form.getQuantity());
        if (form.getRequestId() == null) {
            throw new BusinessException("Не удалось определить номер заявки. Откройте форму выдачи заново.");
        }
        Product product = lockedProduct(productId);
        User performedBy = userService.findActiveByUsername(performedByUsername);
        String recipient = form.getRecipient().trim();
        String comment = trimToNull(form.getComment());

        // Check under the product lock, so concurrent submissions cannot both create an issue.
        Operation existing = operationRepository.findByProductIdAndPerformedByIdAndRequestId(
                productId, performedBy.getId(), form.getRequestId()).orElse(null);
        if (existing != null) {
            if (existing.getQuantity() != requested || !existing.getRecipient().equals(recipient)
                    || !Objects.equals(existing.getComment(), comment)) {
                throw new BusinessException("По этой заявке выдача уже оформлена. Для новой выдачи откройте форму заново.");
            }
            return existing;
        }
        requireActive(product);

        int balanceBefore = product.getQuantity();
        if (requested > balanceBefore) {
            throw new InsufficientStockException(balanceBefore, requested);
        }
        int balanceAfter = balanceBefore - requested;
        product.setQuantity(balanceAfter);

        Operation operation = new Operation(
                product,
                OperationType.ISSUE,
                requested,
                recipient,
                performedBy,
                LocalDateTime.now(),
                balanceBefore,
                balanceAfter,
                comment,
                form.getRequestId());
        Operation saved = operationRepository.save(operation);
        log.info("Выдача: productId={}, quantity={}, balance {} -> {}, performedBy={}",
                productId, requested, balanceBefore, balanceAfter, performedByUsername);
        return saved;
    }

    @Transactional
    public Operation returnProduct(Long productId, ReturnForm form, String performedByUsername) {
        int requested = requirePositive(form.getQuantity());
        Product product = lockedProduct(productId);
        requireActive(product);
        User performedBy = userService.findActiveByUsername(performedByUsername);

        int balanceBefore = product.getQuantity();
        int balanceAfter;
        try {
            balanceAfter = Math.addExact(balanceBefore, requested);
        } catch (ArithmeticException ex) {
            throw new BusinessException("Слишком большое количество для возврата.");
        }
        product.setQuantity(balanceAfter);

        Operation operation = new Operation(
                product,
                OperationType.RETURN,
                requested,
                form.getRecipient().trim(),
                performedBy,
                LocalDateTime.now(),
                balanceBefore,
                balanceAfter,
                trimToNull(form.getComment()),
                null);
        Operation saved = operationRepository.save(operation);
        log.info("Возврат: productId={}, quantity={}, balance {} -> {}, performedBy={}",
                productId, requested, balanceBefore, balanceAfter, performedByUsername);
        return saved;
    }

    @Transactional(readOnly = true)
    public List<Operation> history(Long productId) {
        if (!productRepository.existsById(productId)) {
            throw ResourceNotFoundException.product(productId);
        }
        return operationRepository.findByProductIdOrderByTimestampDescIdDesc(productId);
    }

    @Transactional(readOnly = true)
    public List<Operation> findAll() {
        return operationRepository.findAllByOrderByTimestampDescIdDesc();
    }

    private Product lockedProduct(Long productId) {
        return productRepository.findByIdForUpdate(productId)
                .orElseThrow(() -> ResourceNotFoundException.product(productId));
    }

    private void requireActive(Product product) {
        if (!product.isActive()) {
            throw new ArchivedProductException(product.getName());
        }
    }

    private int requirePositive(Integer quantity) {
        if (quantity == null || quantity <= 0) {
            throw new BusinessException("Количество должно быть больше нуля.");
        }
        return quantity;
    }

    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
