package com.example.AuthenticationServicess.Controller;

import com.example.AuthenticationServicess.Entity.EmpRegistration;
import com.example.AuthenticationServicess.Entity.StudentAdmission;
import com.example.AuthenticationServicess.JwtService;
import com.example.AuthenticationServicess.Repository.EmpRepository;
import com.example.AuthenticationServicess.Service.EmpService;
import com.example.AuthenticationServicess.Service.StudentAdmissionServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class RestControllers {
    @Autowired
    EmpService empService;
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    EmpRepository empRepository;
    @Autowired
    JwtService jwtService;
    @Autowired
    StudentAdmissionServiceImp StudentAdmiService;

    @PostMapping("/registration")
    public ResponseEntity<EmpRegistration>registerStudent( @RequestBody EmpRegistration emp){
        EmpRegistration register= empService.saveEmployee(emp);
        return  new ResponseEntity<>(register, HttpStatus.CREATED);

    }

   @PostMapping("/login")
    public ResponseEntity<String> loginEmployee(@RequestBody EmpRegistration emp){
       System.out.println("jjj");
        UsernamePasswordAuthenticationToken token =
               new UsernamePasswordAuthenticationToken(
                        emp.getEmail(),
                       emp.getPassword()
               );
       EmpRegistration emp3 = empRepository.findByEmail(emp.getEmail());

        Authentication authentication =
                authenticationManager.authenticate(token);

    if(authentication.isAuthenticated()){
        String CreateToken=jwtService.generateToken(emp3);
        return new ResponseEntity<>(CreateToken,HttpStatus.CREATED);

    }
 return new ResponseEntity<>("Invalid Credential",HttpStatus.BAD_GATEWAY);
   }
   @PostMapping("/updateEmployee")
    public ResponseEntity<EmpRegistration> updateEmployee(@RequestBody EmpRegistration emp){
      EmpRegistration employee=  empService.updateEmployee(emp);
      return new ResponseEntity<>(employee,HttpStatus.CREATED);
   }
   @PostMapping("/saveAdmission")
    public ResponseEntity<StudentAdmission>saveStudentAdmission(@RequestBody StudentAdmission std){
     StudentAdmission student=   StudentAdmiService.saveStudent(std);
      return new ResponseEntity<>(student,HttpStatus.CREATED);
   }





}
