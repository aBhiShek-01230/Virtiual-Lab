package com.elevate.server.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.elevate.server.Response.ApiResponse;
import com.elevate.server.dto.AddQuizRequest;
import com.elevate.server.dto.LabRequestDto;
import com.elevate.server.entities.Experiment;
import com.elevate.server.services.LabService;

@RestController
@RequestMapping("/lab")
public class LabController {

  @Autowired
  public LabService labService;

  @PostMapping("/create-lab")
  public ResponseEntity<?> createLab(@RequestBody LabRequestDto labRequestDto) {
    Experiment savedExperiment = labService.createExperiment(labRequestDto);
    return ResponseEntity.ok(savedExperiment);
  }

  @PostMapping("/add-quiz")
  public ResponseEntity<?> addQuiztoLab(@RequestBody AddQuizRequest addQuizRequest) {
    ApiResponse<Boolean> added = labService.addQuiz(addQuizRequest);
    return ResponseEntity.ok(added);
  }
  





    @GetMapping("/experiments")
    public ResponseEntity<ApiResponse<List<Experiment>>> getExperimentsByType(
            @RequestParam String type) {
        
        List<Experiment> experiments = labService.getExperimentsByType(type);

        if (experiments.isEmpty()) {
            return ResponseEntity.ok(new ApiResponse<>(false, "No experiments found", experiments));
        }

        return ResponseEntity.ok(new ApiResponse<>(true, "Experiments fetched successfully", experiments));
    }

    
}

