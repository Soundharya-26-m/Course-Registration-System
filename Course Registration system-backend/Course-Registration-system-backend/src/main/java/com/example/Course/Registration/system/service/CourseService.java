package com.example.Course.Registration.system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Course.Registration.system.model.Course;
import com.example.Course.Registration.system.model.CourseRegistry;
import com.example.Course.Registration.system.repository.CourseRegistryRepo;
import com.example.Course.Registration.system.repository.CourseRepo;

@Service
public class CourseService {
	@Autowired
    CourseRepo courseRepo;
	@Autowired
	CourseRegistryRepo courseRegistryRepo;
	public List<Course> availableCourses() {
		// TODO Auto-generated method stub
		return courseRepo.findAll();
	}
	public List<CourseRegistry> enrolledStudents() {
		// TODO Auto-generated method stub
		return courseRegistryRepo.findAll();
	}
	public void enrollCourse(String name, String emailid, String courseName) {
		// TODO Auto-generated method stub
		CourseRegistry courseRegistry=new CourseRegistry(name,emailid,courseName);
		courseRegistryRepo.save(courseRegistry);
	}

}
