package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.dto.StudentRequestDTO;
import com.example.demo.dto.StudentResponseDTO;
import com.example.demo.entity.Student;
import com.example.demo.exception.StudentNotFoundException;
import com.example.demo.repository.StudentRepository;

@Service

public class StudentServiceImpl implements StudentService {

	private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentResponseDTO createStudent(StudentRequestDTO dto) {
        Student student = new Student(
                dto.getname(),
                dto.getEmail(),
                dto.getCourse(),
                dto.getAge()
        );
        Student saved = studentRepository.save(student);
        return mapToResponse(saved);
    }

    @Override
    public List<StudentResponseDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public StudentResponseDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id: " + id));
        return mapToResponse(student);
    }

    @Override
    public StudentResponseDTO updateStudent(Long id, StudentRequestDTO dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id: " + id));

        student.setName(dto.getname());
        student.setEmail(dto.getEmail());
        student.setCourse(dto.getCourse());
        student.setAge(dto.getAge());

        return mapToResponse(studentRepository.save(student));
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    private StudentResponseDTO mapToResponse(Student student) {
        return new StudentResponseDTO(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getCourse(),
                student.getAge()
        );
    }
//	@Override
//	public Student createStudent(Student student) {
//		// TODO Auto-generated method stub
//		return studentRepository.save(student);
//	}
//
//	@Override
//	public List<Student> getAllStudents() {
//		// TODO Auto-generated method stub
//		return studentRepository.findAll();
//	}
//
//	@Override
//	public Student getStudentById(Long id) {
//		// TODO Auto-generated method stub
//		return studentRepository.findById(id)
//				.orElseThrow(() -> new StudentNotFoundException("student not found by Id:"+id));
//	}
//
//	@Override
//	public Student getUpdateById(Long id, Student student) {
//		// TODO Auto-generated method stub
//		Student existing = getStudentById(id);
//		existing.setName(student.getName());
//		existing.setEmail(student.getEmail());
//		existing.setCourse(student.getCourse());
//		existing.setAge(student.getAge());
//		return studentRepository.save(existing);
//	}
//
//	@Override
//	public void deleteStudent(Long id) {
//		// TODO Auto-generated method stub
//		
//		studentRepository.deleteById(id);
//	}

}
