package com.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.Department;

public interface DepartmentDao extends JpaRepository<Department, Long>{

}
