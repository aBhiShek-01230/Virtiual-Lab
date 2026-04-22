package com.elevate.server.dto;

import lombok.Data;

@Data
public class AddExperimentsToUserRequest {
    private Long userId;
    private Long experimentId;
}
