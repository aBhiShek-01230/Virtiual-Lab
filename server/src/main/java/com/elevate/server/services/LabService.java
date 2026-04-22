package com.elevate.server.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elevate.server.Response.ApiResponse;
import com.elevate.server.dto.AddQuizRequest;
import com.elevate.server.dto.LabRequestDto;
import com.elevate.server.dto.SignUpResponseDto;
import com.elevate.server.entities.Experiment;
import com.elevate.server.entities.Quiz;
import com.elevate.server.repositories.LabRepository;
import com.elevate.server.repositories.QuizRepository;

@Service
public class LabService {

    @Autowired
    private LabRepository labRepository;
    @Autowired
    private QuizRepository quizRepository;

    public Experiment createExperiment(LabRequestDto dto) {
        Experiment experiment = new Experiment();
        experiment.setType(dto.getType());
        experiment.setName(dto.getName());
        experiment.setDescription(dto.getDescription());
        experiment.setSimulation(dto.getSimulation());
        experiment.setQuiz(null); 

        return labRepository.save(experiment);
    }

    public ApiResponse<Boolean> addQuiz(AddQuizRequest addQuizRequest) {
     
     Experiment experiment = labRepository.findById(addQuizRequest.getExperimentId()).orElse(null);

     if(experiment == null){
        return new ApiResponse<>(false, "Experiment not found", null);
     }

     Quiz quiz = quizRepository.findById(addQuizRequest.getQuizId()).orElse(null);
     if(quiz == null){
        return new ApiResponse<>(false, "Quiz not found", null);
     }

     experiment.setQuiz(quiz);
     labRepository.save(experiment);


      return new ApiResponse<>(true, "Quiz added to Experiment", true);
    }

    public List<Experiment> getExperimentsByType(String type) {
        return labRepository.findByType(type);
    }
}
