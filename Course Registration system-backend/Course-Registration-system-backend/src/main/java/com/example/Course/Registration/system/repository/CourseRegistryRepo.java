package com.example.Course.Registration.system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Course.Registration.system.model.CourseRegistry;
@Repository
public interface CourseRegistryRepo extends JpaRepository<CourseRegistry,Integer>{
    
}
