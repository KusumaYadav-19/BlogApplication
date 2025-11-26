package com.BlogApplication.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommentDto {

    @NotBlank(message = "Comment message cannot be blank")
    @NotNull(message = "Comment message is required")
    private String message;

    @NotNull(message = "Post ID is required")
    private Integer postId;
}

