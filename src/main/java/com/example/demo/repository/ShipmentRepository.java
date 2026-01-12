
package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.ShipmentEntity;

@Repository
public interface ShipmentRepository extends JpaRepository<ShipmentEntity, Long> {

	List<ShipmentEntity> findByOrderId(Long orderId);
}
