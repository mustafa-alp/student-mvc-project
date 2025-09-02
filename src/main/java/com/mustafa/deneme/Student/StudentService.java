package com.mustafa.deneme.Student;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentEntity createStudent(StudentEntity student) {
        return studentRepository.save(student);
    }

    public List<StudentEntity> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<StudentEntity> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public List<StudentDto> getAllStudentsDto() {
        List<StudentEntity> students = getAllStudents();
        ArrayList<StudentDto> dtos = new ArrayList<>();
        for (StudentEntity student : students) {
            StudentDto dto = new StudentDto();
            dto.setId(student.getId());
            dto.setUserName(student.getUserName());
            dto.setLastName(student.getLastName());
            dto.setSection(student.getSection());
            dto.setNote(student.getNote());
            dtos.add(dto);
        }
        return dtos;
    }

    public StudentEntity updateStudent(Long id, StudentDto dto) {
        StudentEntity student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        student.setUserName(dto.getUserName());
        student.setLastName(dto.getLastName());
        student.setSection(dto.getSection());
        student.setNote(dto.getNote());
        return studentRepository.save(student);
    }

    public void deleteStudent(Long id){
        studentRepository.deleteById(id);
    }
}