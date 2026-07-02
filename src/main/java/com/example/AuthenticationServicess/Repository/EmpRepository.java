package com.example.AuthenticationServicess.Repository;

import com.example.AuthenticationServicess.Entity.EmpRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpRepository extends JpaRepository<EmpRegistration,Integer> {
     EmpRegistration findByEmail(String username);

}
