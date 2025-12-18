package com.example.Jwt_example.Controler;

import com.example.Jwt_example.Entity.User;
import com.example.Jwt_example.Response.LoginResponse;
import com.example.Jwt_example.Service.JwtService;
import com.example.Jwt_example.Services.AuthenticationService;
import com.example.Jwt_example.dto.LoginUserDto;
import com.example.Jwt_example.dto.RegisterUserDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

    @RequestMapping("/auth")
    @RestController
    public class AuthenticationControler {
        private final JwtService jwtService;

        private final AuthenticationService authenticationService;

        public AuthenticationControler(JwtService jwtService, AuthenticationService authenticationService) {
            this.jwtService = jwtService;
            this.authenticationService = authenticationService;
        }

        @PostMapping("/signup")
        public ResponseEntity<User> register(@RequestBody RegisterUserDto registerUserDto) {
            User registeredUser = authenticationService.signup(registerUserDto);

            return ResponseEntity.ok(registeredUser);
        }

        @PostMapping("/login")
        public ResponseEntity<LoginResponse> authenticate(@RequestBody LoginUserDto loginUserDto) {
            User authenticatedUser = authenticationService.authenticate(loginUserDto);

            String jwtToken = jwtService.generateToken(authenticatedUser);


            LoginResponse loginResponse = new LoginResponse().setToken(jwtToken).setExpiresIn(jwtService.getExpirationTime());

            return ResponseEntity.ok(loginResponse);
        }
    }

