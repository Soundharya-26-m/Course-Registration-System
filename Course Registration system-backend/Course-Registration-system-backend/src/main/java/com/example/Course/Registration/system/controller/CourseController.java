package com.example.Course.Registration.system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Course.Registration.system.model.Course;
import com.example.Course.Registration.system.model.CourseRegistry;
import com.example.Course.Registration.system.service.CourseService;

@RestController
@CrossOrigin(origins={"http://localhost:5500","http://127.0.0.1:5500"})
public class CourseController {
	@Autowired
	CourseService courseService;

	@GetMapping("courses")
	public List<Course> availableCourses() {
		return courseService.availableCourses();
	}

	@GetMapping("/courses/enrolled")
	public List<CourseRegistry> enrolledStudents() {
		return courseService.enrolledStudents();
	}
	
	@PostMapping("/courses/register")
	public String enrollCourse(@RequestParam("name") String name,
			@RequestParam("emailid") String emailid,
			@RequestParam("courseName") String courseName
			) {
		courseService.enrollCourse(name,emailid,courseName);
		return "Congratulations! "+name+" Enrollment successful for "+courseName; 
}}
