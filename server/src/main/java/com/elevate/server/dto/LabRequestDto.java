package com.elevate.server.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LabRequestDto {

    private String type;
    private String name;
    private String description;
    private String simulation;
}
