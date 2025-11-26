package com.BlogApplication.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PostDto {

    @NotBlank(message = "Post title cannot be blank")
    @NotNull(message = "Post title is required")
    private String title;

    @NotBlank(message = "Post content cannot be blank")
    @NotNull(message = "Post content is required")
    private String content;

    private String image;

    @NotNull(message = "User ID is required")
    private Integer userId;

    @NotNull(message = "Category ID is required")
    private Integer categoryId;
}

