package com.example.demo.controller;

import com.example.demo.dto.request.ApiResponse;
import com.example.demo.dto.request.AuthenticationRequest;
import com.example.demo.dto.request.IntrospectRequest;
import com.example.demo.dto.response.AuthenticationResponse;
import com.example.demo.dto.response.IntrospectResponse;
import com.example.demo.service.AuthenticationService;
import com.nimbusds.jose.JOSEException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;

import static org.springframework.security.core.userdetails.User.builder;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {
    private final AuthenticationService authenticationService;
    @PostMapping("/log-in")
    ApiResponse<AuthenticationResponse>authenticated(@RequestBody AuthenticationRequest request){
        var  result =  authenticationService.authenticated(request);
        return ApiResponse.<AuthenticationResponse> builder()
                .result (result)
                .build();
    }
    @PostMapping("/introspect")
    ApiResponse<IntrospectResponse>authenticated(@RequestBody IntrospectRequest request) throws ParseException, JOSEException {
        var  result =  authenticationService.introspect(request);
        return ApiResponse.<IntrospectResponse> builder()
                .result (result)
                .build();
    }

}
