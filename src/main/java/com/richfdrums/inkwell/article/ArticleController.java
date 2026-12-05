package com.richfdrums.inkwell.article;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/articles")
class ArticleController {

    private static final String ID_PATH_MAPPING = "/{id}";

    private final ArticleService articleService;

    ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    // GET /api/articles
    @GetMapping
    List<ArticleResponse> getAllArticles() {
        return articleService.findAll();
    }

    // GET /api/articles/{id}
    @GetMapping(ID_PATH_MAPPING)
    ArticleResponse getArticleById(@PathVariable Long id) {
        return articleService.getById(id);
    }

    // POST /api/articles
    @PostMapping
    ResponseEntity<ArticleResponse> createArticle(@Valid @RequestBody CreateArticleRequest request) {
        ArticleResponse response = articleService.create(request);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path(ID_PATH_MAPPING)
            .buildAndExpand(response.id())
            .toUri();

        return ResponseEntity.created(location).body(response);
    }

    // PUT /api/articles/{id}
    @PutMapping(ID_PATH_MAPPING)
    ArticleResponse updateArticle(
            @PathVariable Long id,
            @Valid @RequestBody UpdateArticleRequest request) {
        return articleService.update(id, request);
    }

    // DELETE /api/articles/{id}
    @DeleteMapping(ID_PATH_MAPPING)
    ResponseEntity<Void> deleteArticle(@PathVariable Long id) {
        articleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
