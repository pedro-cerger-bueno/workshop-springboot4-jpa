package com.projeto_spring.InicioSpring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.projeto_spring.InicioSpring.entities.Order;


public interface OrderRepository extends JpaRepository<Order, Long> {
}
