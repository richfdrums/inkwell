package com.richfdrums.inkwell.article;

import java.time.Instant;

record ArticleResponse(
        Long id,
        String title,
        String body,
        Instant createdAt,
        Instant updatedAt
    ) {

    public static ArticleResponse from(Article article) {
        return new ArticleResponse(article.getId(), article.getTitle(), article.getBody(),
                article.getCreatedAt(), article.getUpdatedAt());
    }
}
