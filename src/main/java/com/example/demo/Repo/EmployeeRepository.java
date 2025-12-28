package com.example.demo.Repo;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Employeedto;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employeedto, Integer>{

	Employeedto findByUsername(String username);
}
