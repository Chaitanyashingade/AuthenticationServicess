package com.example.AuthenticationServicess.Service;

import com.example.AuthenticationServicess.Entity.EmpRegistration;
import com.example.AuthenticationServicess.Repository.EmpRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpService implements UserDetailsService  {
    @Autowired
    EmpRepository empRepository;
    @Autowired
    PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        EmpRegistration employee=empRepository.findByEmail(email);
        List<SimpleGrantedAuthority> authorities = List.of(
                new SimpleGrantedAuthority("ROLE_" + employee.getRole()));
        if (employee==null){
            throw new UsernameNotFoundException("Employee Not Found.");

        }
        return
                new User(employee.getEmail(),
                        employee.getPassword(),
                        authorities);
    }

    public EmpRegistration saveEmployee(EmpRegistration emp){
        String encodePassword=passwordEncoder.encode(emp.getPassword());
        emp.setPassword(encodePassword);
        EmpRegistration employee=  empRepository.save(emp);
        return employee;
    }
    public EmpRegistration updateEmployee(EmpRegistration emp){
       empRepository.findById(emp.getId()).orElse(null);
       emp.setSname(emp.getSname());
       emp.setPassword(emp.getPassword());
       emp.setEmail(emp.getEmail());
       emp.setRole(emp.getRole());
       EmpRegistration emp1=empRepository.save(emp);
       return emp1;

    }
}
