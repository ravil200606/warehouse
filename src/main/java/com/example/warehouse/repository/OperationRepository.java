package com.example.warehouse.repository;

import com.example.warehouse.entity.Operation;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OperationRepository extends JpaRepository<Operation, Long> {

    Optional<Operation> findByProductIdAndPerformedByIdAndRequestId(Long productId, Long performedById, UUID requestId);

    @EntityGraph(attributePaths = {"performedBy"})
    List<Operation> findByProductIdOrderByTimestampDescIdDesc(Long productId);

    @EntityGraph(attributePaths = {"product", "performedBy"})
    List<Operation> findAllByOrderByTimestampDescIdDesc();
}
