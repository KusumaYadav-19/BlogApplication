package com.BlogApplication.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDto {

    @NotBlank(message = "Category title cannot be blank")
    @NotNull(message = "Category title is required")
    private String title;

    private String description;
}

