package com.projeto_spring.InicioSpring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.projeto_spring.InicioSpring.entities.User;


public interface UserRepository extends JpaRepository<User, Long> {
	
}
