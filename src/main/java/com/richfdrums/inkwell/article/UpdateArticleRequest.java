package com.richfdrums.inkwell.article;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

record UpdateArticleRequest(
        @NotBlank(message = "Title is required!")
        @Size(max = 256, message = "Title cannot exceed 256 characters!")
        String title,

        @NotBlank(message = "Body is required!")
        @Size(max = 100_000, message = "Body cannot exceed 100,000 characters!")
        String body
    ) {
}
