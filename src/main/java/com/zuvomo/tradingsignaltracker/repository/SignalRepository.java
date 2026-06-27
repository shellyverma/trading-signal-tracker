package com.zuvomo.tradingsignaltracker.repository;

import com.zuvomo.tradingsignaltracker.entity.Signal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SignalRepository extends JpaRepository<Signal, Long> {

}