package com.project.todo.dto.request;

import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record UpdateTodoRequest(@Size(min = 3, max = 30, message = "Title must consist of 3-30 characters!")
                                String title,
                                @Size(min = 3, max = 150, message = "Title must consist of 3-150 characters!")
                                String description,
                                Boolean completed) {

}
