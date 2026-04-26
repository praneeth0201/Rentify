package com.rentify.demo.controller;

import com.rentify.demo.DTO.LoginRequest;
import com.rentify.demo.DTO.LoginResponse;
import com.rentify.demo.Security.JwtUtil;
import com.rentify.demo.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    public AuthController(AuthenticationManager authenticationManager,JwtUtil jwtUtil){
        this.authenticationManager=authenticationManager;
        this.jwtUtil=jwtUtil;

    }


    @PostMapping("/auth/login")
    public ResponseEntity<?> authorize(@RequestBody LoginRequest request){
//        Boolean success=userService.authUser(request.getUserName(),request.getPassword());


        Authentication status=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUserName(),request.getPassword()));

       String userName=status.getName();

        List<String> roles=status.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList();


        String token=jwtUtil.generateToken(userName,roles);


        return ResponseEntity.ok(new LoginResponse("Login Successfull",userName,token,roles,roles.getFirst()));
    }


    @PreAuthorize("hasRole('TENET')")
    @GetMapping("/hello")
    public String hello(){
        System.out.println("hello");
        return "hello";
    }

}
