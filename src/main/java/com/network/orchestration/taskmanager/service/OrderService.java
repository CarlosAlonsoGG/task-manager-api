package com.network.orchestration.taskmanager.service;

import java.time.LocalDateTime;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.network.orchestration.taskmanager.enums.OrderStatus;
import com.network.orchestration.taskmanager.model.LogEntry;
import com.network.orchestration.taskmanager.model.Order;
import com.network.orchestration.taskmanager.repository.LogEntryRepository;
import com.network.orchestration.taskmanager.repository.OrderRepository;
import com.network.orchestration.taskmanager.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final LogEntryRepository logEntryRepository;


    @Autowired
    public OrderService(OrderRepository orderRepository, LogEntryRepository logEntryRepository){
        this.orderRepository = orderRepository;
        this.logEntryRepository = logEntryRepository;
    }

    @Transactional
    public Order saveOrder(Order order){
        order.setCreatedAt(LocalDateTime.now());
        order.setOrderStatus(OrderStatus.PENDING);
        order.setRetryCount(0);
        order.setUpdatedAt(LocalDateTime.now());
        
        Order savedOrder = orderRepository.save(order);
        return savedOrder;
    }
    public Order getByIdOrder(Long id){
        return orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Not found the order with the ID:" + id));
    }

    public Order updatedOrderStatus(Long id, OrderStatus status){
        Order order = getByIdOrder(id);
        order.setUpdatedAt(LocalDateTime.now());
        order.setOrderStatus(status);

        LogEntry log = new LogEntry();
        log.setOrder(order);
        log.setAction("STATUS_UPDATE");
        log.setMessage("The status was updated to: " + status);
        log.setTimesstamp(LocalDateTime.now());
        logEntryRepository.save(log);
        return orderRepository.save(order);
    }

    @Transactional
    public void handleRetry(Long id,String errorMessage){
        Order order = getByIdOrder(id);

        if(order.getRetryCount() < order.getMaxRetries()){
            order.setRetryCount(order.getRetryCount()+1);
            order.setOrderStatus(OrderStatus.PROCESSING);
        }else{
            order.setOrderStatus(OrderStatus.FAILED);
        }
        orderRepository.save(order);

        LogEntry log = new LogEntry();
        log.setOrder(order);
        log.setTimesstamp(LocalDateTime.now());

        if(order.getOrderStatus() == OrderStatus.FAILED){
            log.setAction("MAX_RETRIES_REACHED");
            log.setMessage("Error");
        }else{
            log.setAction("RETRY_ATTEMPT");
            log.setMessage("Error intened " + order.getRetryCount() + "ERROR: " + errorMessage);
        }
        logEntryRepository.save(log);
    }

    

    


}
