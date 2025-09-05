package com.sboot.repo;

import org.springframework.data.repository.CrudRepository;

import com.sboot.entity.Employee;

public interface IEmployee extends CrudRepository<Employee, Integer> {

}
