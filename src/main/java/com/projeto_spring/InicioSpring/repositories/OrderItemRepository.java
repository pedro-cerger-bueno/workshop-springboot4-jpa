package com.projeto_spring.InicioSpring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projeto_spring.InicioSpring.entities.OrderItem;
import com.projeto_spring.InicioSpring.entities.pk.OrderItemPK;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPK> {

}
