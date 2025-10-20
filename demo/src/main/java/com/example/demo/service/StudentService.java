package com.example.demo.service;

import com.example.demo.dao.Student;
import com.example.demo.dto.StudentDTO;

public interface StudentService {
    
    public StudentDTO getStudentById(long id);
    
    public Long addNewStudent(StudentDTO studentDTO);

    public void deleteStudentById(long id);

    public StudentDTO updataStudentById(long id, String name, String email);
}
