package com.richfdrums.inkwell.article;

import java.net.URI;
import java.util.Objects;

import com.richfdrums.inkwell.config.InkwellProperties;
import com.richfdrums.inkwell.web.PageResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/articles")
class ArticleController {

    private static final String ID_PATH_MAPPING = "/{id}";

    private final ArticleService articleService;
    private final InkwellProperties properties;

    ArticleController(ArticleService articleService, InkwellProperties properties) {
        this.articleService = articleService;
        this.properties = properties;
    }

    // GET /api/articles
    @GetMapping
    PageResponse<ArticleResponse> getAllArticles(
        @RequestParam(defaultValue = "0") @Min(0) int page,
        @RequestParam(required = false) @Min(1) @Max(InkwellProperties.MAX_PAGE_SIZE) Integer size) {

        return articleService.findAll(page, Objects.requireNonNullElse(size, properties.defaultPageSize()));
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
