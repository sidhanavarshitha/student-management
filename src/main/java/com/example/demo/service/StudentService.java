package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.StudentRequestDTO;
import com.example.demo.dto.StudentResponseDTO;
import com.example.demo.entity.Student;

public interface StudentService {
	StudentResponseDTO createStudent(StudentRequestDTO dto);

	List<StudentResponseDTO> getAllStudents();

	StudentResponseDTO getStudentById(Long id);

	StudentResponseDTO updateStudent(Long id, StudentRequestDTO dto);

	void deleteStudent(Long id);
}
