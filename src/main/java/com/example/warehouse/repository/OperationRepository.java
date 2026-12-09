package com.example.warehouse.repository;

import com.example.warehouse.entity.Operation;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OperationRepository extends JpaRepository<Operation, Long> {

    @EntityGraph(attributePaths = {"performedBy"})
    List<Operation> findByProductIdOrderByTimestampDescIdDesc(Long productId);

    @EntityGraph(attributePaths = {"product", "performedBy"})
    List<Operation> findAllByOrderByTimestampDescIdDesc();
}
