package com.elevate.server.controllers;

import org.springframework.http.HttpStatus;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.elevate.server.Response.ApiResponse;
import com.elevate.server.dto.AddExperimentsToUserRequest;
import com.elevate.server.dto.AddQuizRequest;
import com.elevate.server.dto.LoginRequestDto;
import com.elevate.server.dto.SignUpRequestDto;
import com.elevate.server.dto.SignUpResponseDto;
import com.elevate.server.entities.Experiment;
import com.elevate.server.services.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<SignUpResponseDto>> registerUser(@RequestBody SignUpRequestDto signUpRequestDto) {
        ApiResponse<SignUpResponseDto> response = userService.register(signUpRequestDto);
        if (!response.isSuccess()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<SignUpResponseDto>> loginUser(@RequestBody LoginRequestDto loginRequestDto) {
        ApiResponse<SignUpResponseDto> response = userService.login(loginRequestDto);
        if (!response.isSuccess()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping("/add-experiment")
    public ResponseEntity<?> addExperimentToUser(@RequestBody AddExperimentsToUserRequest addExperimentsToUserRequest) {
        ApiResponse<Boolean> added = userService.addExperiment(addExperimentsToUserRequest);
        return ResponseEntity.ok(added);
    }

    @GetMapping("/all-experiment")
    public ResponseEntity<ApiResponse<List<Experiment>>> getAllStudentExperiments(
            @RequestParam Long id) {

        ApiResponse<List<Experiment>> response = userService.getAllExperiments(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<SignUpResponseDto>> getUser(@RequestParam Long id) {
        ApiResponse<SignUpResponseDto> response = userService.getUserById(id);
        return ResponseEntity.ok(response);
    }

}
