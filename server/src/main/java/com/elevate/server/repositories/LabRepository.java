package com.elevate.server.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.elevate.server.entities.Experiment;

public interface LabRepository extends JpaRepository<Experiment, Long> {
   List<Experiment> findByType(String type);
}
