package com.network.orchestration.taskmanager.repository;


import org.springframework.stereotype.Repository;
import com.network.orchestration.taskmanager.model.LogEntry;
import com.network.orchestration.taskmanager.model.Order;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


@Repository
public interface LogEntryRepository extends JpaRepository<LogEntry,Long> {
    

    //To see all the historial of a specific order (sort by time)
    List<LogEntry> findByOrderByTimesstampDesc(Order order);

    //This method is to log filter by specific microservices
    List<LogEntry> findByAutoService(String autoService);


    List<LogEntry> findByLogLevel(String logLevel);

    List<LogEntry> findByOrderAndLogLevel(Order order, String logLevel);
}
