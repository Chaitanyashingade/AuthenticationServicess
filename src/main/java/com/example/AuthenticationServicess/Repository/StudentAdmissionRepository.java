package com.example.AuthenticationServicess.Repository;

import com.example.AuthenticationServicess.Entity.StudentAdmission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentAdmissionRepository extends JpaRepository<StudentAdmission,Long> {

}
