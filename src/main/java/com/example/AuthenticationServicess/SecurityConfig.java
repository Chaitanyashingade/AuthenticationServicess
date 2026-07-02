package com.example.AuthenticationServicess;

import com.example.AuthenticationServicess.Service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {
    @Autowired
    EmpService empService;
    @Autowired
    JwtFilter jwtFilter;

    @Bean
    PasswordEncoder pwdEncoder(){
        return new  BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authProviders(){
        DaoAuthenticationProvider authProvider=new DaoAuthenticationProvider(empService);
        authProvider.setPasswordEncoder(pwdEncoder());
        return authProvider;

    }
    @Bean
    public AuthenticationManager authManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
   public SecurityFilterChain allowUsers(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable());
        http.authorizeHttpRequests(req->
                req.requestMatchers("/login","/registration","/saveAdmission").permitAll()
                        .requestMatchers("/updateEmployee").hasRole("ADMIN")
                        .anyRequest().authenticated());
        http.httpBasic(hb->hb.disable());
         http.formLogin(f->f.disable());
        http.addFilterBefore(jwtFilter,
                UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

}
