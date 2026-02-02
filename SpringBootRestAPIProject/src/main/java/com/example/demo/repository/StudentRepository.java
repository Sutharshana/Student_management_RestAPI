package com.example.demo.repository;
//package com.sjprogramming.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import  com.example.demo.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{
//<class name, data type> 
}