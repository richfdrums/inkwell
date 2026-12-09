package com.richfdrums.inkwell.article;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

record CreateArticleRequest(
    @NotBlank
    @Size(max = 256)
    String title,

    @NotBlank
    @Size(max = 100_000)
    String body) {
}
