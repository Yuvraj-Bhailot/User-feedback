package com.uf.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uf.entity.Users;

public interface UsersRepository extends JpaRepository<Users, Integer>{

}
