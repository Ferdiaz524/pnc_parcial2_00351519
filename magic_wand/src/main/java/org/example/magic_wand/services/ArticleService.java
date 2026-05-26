package org.example.magic_wand.services;

import jakarta.persistence.EntityNotFoundException;
import org.example.magic_wand.domain.dto.response.ArticleResponse;
import org.example.magic_wand.domain.entities.MagicArticle;
import org.example.magic_wand.repositories.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;


    public ArticleService(ArticleRepository gameRepository) {
        this.articleRepository = gameRepository;
    }
    public List<ArticleResponse> getAll() {
        return articleRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public ArticleResponse getById(UUID id) {
        MagicArticle article = ArticleResponse.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Game", id));
        return toResponse(article);
    }



    public ArticleResponse toResponse(MagicArticle article) {
        ArticleResponse resp = new ArticleResponse();
        resp.setId(article.getId());
        resp.setName(article.getName());
        resp.getType(article.getType());
        resp.getProvider(article.getProvider());



        return resp;
    }

}
