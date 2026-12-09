package com.richfdrums.inkwell.article;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

import com.richfdrums.inkwell.web.PageResponse;
import org.springframework.stereotype.Service;

@Service
class ArticleService {

    private final ConcurrentMap<Long, Article> articles = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    PageResponse<ArticleResponse> findAll(int page, int size) {
        long total = articles.size();
        long offset = (long) page * size;

        List<ArticleResponse> content = articles.values().stream()
            .sorted(Comparator.comparingLong(Article::getId))
            .skip(offset)
            .limit(size)
            .map(ArticleResponse::from)
            .toList();

        return PageResponse.of(content, page, size, total);
    }

    ArticleResponse getById(Long id) {
        Article foundArticle = articles.get(id);

        if (foundArticle == null) {
            throw new ArticleNotFoundException(id);
        }

        return ArticleResponse.from(foundArticle);
    }

    ArticleResponse create(CreateArticleRequest request) {
        Long id = nextId.getAndIncrement();
        Instant now = Instant.now();

        Article newArticle = new Article();
        newArticle.setId(id);
        newArticle.setTitle(request.title());
        newArticle.setBody(request.body());
        newArticle.setCreatedAt(now);
        newArticle.setUpdatedAt(now);

        articles.put(id, newArticle);
        return ArticleResponse.from(newArticle);
    }

    ArticleResponse update(Long id, UpdateArticleRequest request) {
        Article updatedArticle = articles.computeIfPresent(id, (key, existing) -> {
            Article updated = new Article();
            updated.setId(id);
            updated.setTitle(request.title());
            updated.setBody(request.body());
            updated.setCreatedAt(existing.getCreatedAt());
            updated.setUpdatedAt(Instant.now());
            return updated;
        });

        if (updatedArticle == null) {
            throw new ArticleNotFoundException(id);
        }
        return ArticleResponse.from(updatedArticle);
    }

    void delete(Long id) {
        Article deletedArticle = articles.remove(id);

        if (deletedArticle == null) {
            throw new ArticleNotFoundException(id);
        }
    }
}
