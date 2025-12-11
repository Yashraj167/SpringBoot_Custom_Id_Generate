package com.jsp.custom_id_gen.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.custom_id_gen.entity.Employee;

public interface EmpReo extends JpaRepository<Employee, String> {

}
