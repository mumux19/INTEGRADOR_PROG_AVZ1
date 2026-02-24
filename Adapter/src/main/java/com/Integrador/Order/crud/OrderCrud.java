package com.Integrador.Order.crud;

import com.Integrador.Order.entity.OrderData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderCrud extends JpaRepository<OrderData, Long> {


}
