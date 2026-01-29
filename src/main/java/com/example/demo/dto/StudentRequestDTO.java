package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class StudentRequestDTO {

	@NotBlank(message = "name must not be empty")
	private String name;

	@Email(message = "email should be valid")
	@NotBlank(message = "email should not be empty")
	private String email;

	@NotBlank(message = "course should not be empty")
	private String course;

	@Min(value = 18, message = "age should be atleast 18")
	private int age;

	public String getname() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

}
