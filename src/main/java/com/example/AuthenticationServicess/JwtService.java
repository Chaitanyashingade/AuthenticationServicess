package com.example.AuthenticationServicess;

import com.example.AuthenticationServicess.Entity.EmpRegistration;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtService {

    private String SecreteKey="ChaitanyaAkshayJTanmayRutvikSaurabhSamiksha";

    private Key getKey(){
        return Keys.hmacShaKeyFor(SecreteKey.getBytes());
    }
//    public String generateToken(String email,String role){
//        Map<String,Object> claims=new HashMap<>();
//        claims.put("role",role);
//
//        return Jwts.builder()
//                .issuer("BrainWork Narhe")
//                .claims(claims)
//                .subject(email)
//                .issuedAt(new Date())
//                .expiration(new Date(System.currentTimeMillis()+600000))
//                .signWith(getKey())
//                .compact();
//    }
public String generateToken(EmpRegistration emp) {

    return Jwts.builder()
            .subject(emp.getEmail())
            .claim("id", emp.getId())
            .claim("role", emp.getRole())
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
            .signWith(getKey())
            .compact();
}

//    public String generateToken(String email){
////        Map<String ,Object>claims=new HashMap<>();
////        claims.put("role",role);
//        return Jwts.builder()
//                .issuer("BrainWork Narhe")
//                .subject(email)
////                .setClaims(claims)
//                .issuedAt(new Date())
//                .expiration(new Date(System.currentTimeMillis()+1000*60*10))
//                .signWith(getKey())
//                .compact();
//    }
    public String extractUsername(String token){
        Claims claims=Jwts.parser()
                .verifyWith((javax.crypto.SecretKey)getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims.getSubject();

    }
}
