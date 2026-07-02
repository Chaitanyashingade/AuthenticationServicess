package com.example.AuthenticationServicess.Service;

import com.example.AuthenticationServicess.Entity.StudentAdmission;
import com.example.AuthenticationServicess.Repository.StudentAdmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public interface StudentAdmissionService {
    public StudentAdmission saveStudent(StudentAdmission std);
}
