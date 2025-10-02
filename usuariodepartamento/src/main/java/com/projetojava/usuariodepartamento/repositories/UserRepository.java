package com.projetojava.usuariodepartamento.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetojava.usuariodepartamento.entities.User;

public interface  UserRepository extends JpaRepository<User, Long>{

}
