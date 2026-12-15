package com.projeto_spring.InicioSpring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projeto_spring.InicioSpring.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{
}
