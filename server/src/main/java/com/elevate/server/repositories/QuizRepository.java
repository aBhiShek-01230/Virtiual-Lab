package com.elevate.server.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.elevate.server.entities.Quiz;

public interface QuizRepository extends JpaRepository<Quiz, String> {
}
