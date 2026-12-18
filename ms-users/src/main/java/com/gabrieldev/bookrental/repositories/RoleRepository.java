package com.gabrieldev.bookrental.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gabrieldev.bookrental.entities.Role;

public interface RoleRepository extends JpaRepository<Role, Integer> {

}
