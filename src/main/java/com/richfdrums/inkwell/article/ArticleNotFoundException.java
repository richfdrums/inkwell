package com.richfdrums.inkwell.article;

public class ArticleNotFoundException extends RuntimeException {

    private final Long articleId;

    public ArticleNotFoundException(Long articleId) {
        super(String.format("Article not found: [%s]", articleId));
        this.articleId = articleId;
    }

    public Long getArticleId() {
        return articleId;
    }
}
