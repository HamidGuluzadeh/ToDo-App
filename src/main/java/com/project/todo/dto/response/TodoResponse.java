package com.project.todo.dto.response;

import lombok.Builder;

import java.time.Instant;

@Builder
public record TodoResponse(String title,
                           String description,
                           Boolean completed,
                           Instant createdAt,
                           Instant updatedAt) {

}
