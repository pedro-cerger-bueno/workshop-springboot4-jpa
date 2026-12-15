package com.projeto_spring.InicioSpring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projeto_spring.InicioSpring.entities.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{
}
