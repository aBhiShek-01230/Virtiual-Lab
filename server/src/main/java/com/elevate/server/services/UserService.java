package com.elevate.server.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elevate.server.Response.ApiResponse;
import com.elevate.server.dto.AddExperimentsToUserRequest;
import com.elevate.server.dto.LoginRequestDto;
import com.elevate.server.dto.SignUpRequestDto;
import com.elevate.server.dto.SignUpResponseDto;
import com.elevate.server.entities.Experiment;
import com.elevate.server.entities.User;
import com.elevate.server.repositories.LabRepository;
import com.elevate.server.repositories.UserRepository;

@Service
public class UserService {
  @Autowired
  public UserRepository userRepository;
  @Autowired
  public LabRepository labRepository;

 public ApiResponse<SignUpResponseDto> register(SignUpRequestDto signUpRequestDto) {

    if (userRepository.findByUsername(signUpRequestDto.getUsername()).isPresent()) {
        return new ApiResponse<>(false, "Username already exists!", null);
    }

    if (userRepository.findByEmail(signUpRequestDto.getEmail()).isPresent()) {
        return new ApiResponse<>(false, "Email already exists!", null);
    }

    User user = new User();
    user.setUsername(signUpRequestDto.getUsername());
    user.setFullName(signUpRequestDto.getFullName());
    user.setPassword(signUpRequestDto.getPassword()); // ⚠️ hash this in real apps
    user.setEmail(signUpRequestDto.getEmail());

    User savedUser = userRepository.save(user);

    SignUpResponseDto responseDto = new SignUpResponseDto(
        savedUser.getId(),
        savedUser.getFullName(),
        savedUser.getUsername(),
        savedUser.getEmail(),
        savedUser.getId()
      
    );

    return new ApiResponse<>(true, "User registered successfully!", responseDto);
}

  public ApiResponse<SignUpResponseDto> login(LoginRequestDto loginRequestDto) {

    User user = userRepository.findByEmail(loginRequestDto.getEmail())
        .orElse(null);

    if (user == null) {
      return new ApiResponse<>(false, "User not found", null);
    }

    if (!user.getPassword().equals(loginRequestDto.getPassword())) {
      return new ApiResponse<>(false, "Invalid credentials", null);
    }

    SignUpResponseDto responseDto = new SignUpResponseDto(
                user.getId(),
                user.getUsername(),
                user.getFullName(),
                user.getEmail(),
                user.getId()
        );

        return new ApiResponse<>(true, "Login successful", responseDto);
  }

   public ApiResponse<Boolean> addExperiment(AddExperimentsToUserRequest dto) {
     
     User user = userRepository.findById(dto.getUserId()).orElse(null);

     if(user == null){
        return new ApiResponse<>(false, "user not found", null);
     }

     Experiment experiment = labRepository.findById(dto.getExperimentId()).orElse(null);
     if(experiment == null){
        return new ApiResponse<>(false, "experiment not found", null);
     }

    if (user.getCompletedExperiments() == null) {
        user.setCompletedExperiments(new ArrayList<>());
    }

    if (!user.getCompletedExperiments().contains(experiment.getId())) {
        user.getCompletedExperiments().add(experiment.getId());
    }

    userRepository.save(user);

      return new ApiResponse<>(true, "Experiment added", true);
    }
 

    public ApiResponse<List<Experiment>> getAllExperiments(Long userId) {
    User user = userRepository.findById(userId).orElse(null);
    if (user == null) {
        return new ApiResponse<>(false, "User not found", null);
    }

    List<Experiment> experiments = labRepository.findAllById(user.getCompletedExperiments());
    return new ApiResponse<>(true, "Completed experiments fetched", experiments);
}




public ApiResponse<SignUpResponseDto> getUserById(Long id) {
    User user = userRepository.findById(id).orElse(null);

    if (user == null) {
        return new ApiResponse<>(false, "User not found", null);
    }

    // Convert User -> SignUpResponseDto
    SignUpResponseDto responseDto = new SignUpResponseDto(
        user.getId(),
        user.getFullName(),
        user.getUsername(),
        user.getEmail(),
        user.getId()
      
    );

    return new ApiResponse<>(true, "User fetched successfully", responseDto);
}

}
