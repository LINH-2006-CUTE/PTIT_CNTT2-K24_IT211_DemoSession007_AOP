package com.example.demotestss07.service;

import com.example.demotestss07.model.dto.request.StudentDTO;
import com.example.demotestss07.model.entity.Student;
import com.example.demotestss07.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    // them moi sinh vien
    public Student create(StudentDTO studentDTO) {
        Student student = new Student();
        student.setName(studentDTO.getName());
        student.setAge(studentDTO.getAge());
        student.setEmail(studentDTO.getEmail());
        return studentRepository.save(student);
    }

    // lay danh saach sinh vien
    public List<Student> findByName(String name) {
        return studentRepository.findAll();
    }

    //lay thong tin sinh vien theo ID, neu khong co se nem loi ra ngoai
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Khong tim thay sinh vien co ID" + id));
    }
}
