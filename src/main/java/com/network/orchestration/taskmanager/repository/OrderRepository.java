package com.network.orchestration.taskmanager.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.network.orchestration.taskmanager.enums.OrderStatus;
import com.network.orchestration.taskmanager.model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long>{
    // 1. Fundamental para el Orquestador: ¿Qué órdenes están pendientes de procesar?
    List<Order> findByOrderStatus(OrderStatus status);

    // 2. Para el sistema de reintentos: ¿Qué órdenes fallaron y ya les toca su siguiente intento?
    List<Order> findByOrderStatusAndNextRetryAtBefore(OrderStatus status, LocalDateTime now);

    // 3. Trazabilidad distribuida: Buscar por el ID de correlación que viene de otros microservicios
    Optional<Order> findByCorrelationId(String correlationId);

    // 4. Monitoreo: Ver órdenes de un servicio específico (ej: "inventory-service")
    List<Order> findByServiceName(String serviceName);

    // 5. Gestión de fallos: Órdenes que ya agotaron sus reintentos
    List<Order> findByRetryCountGreaterThanEqual(Integer maxRetries);
}
