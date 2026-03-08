package com.example.Course.Registration.system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CourseRegistry {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id; // no need to provide value
	private String name;
	private String emailid;
	private String courseName;

	public CourseRegistry(String name, String emailid, String courseName) {
		// TODO Auto-generated constructor stub
		this.name=name;
		this.emailid=emailid;
		this.courseName=courseName;
		}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmailid() {
		return emailid;
	}

	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
    public CourseRegistry() {
    }
    }

