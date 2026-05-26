package com.example.themagicwand.common.mappers;

import com.example.themagicwand.domain.dto.request.CreateMagicArticleRequest;
import com.example.themagicwand.domain.dto.request.CreateMagicProviderRequest;
import com.example.themagicwand.domain.dto.request.UpdateMagicArticleRequest;
import com.example.themagicwand.domain.dto.response.MagicArticleResponse;
import com.example.themagicwand.domain.dto.response.MagicProviderResponse;
import com.example.themagicwand.domain.entities.MagicArticle;
import com.example.themagicwand.domain.entities.MagicProvider;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class MagicArticleMapper {
    public MagicArticle toEntityArticleCreate(CreateMagicArticleRequest request) {
        return MagicArticle.builder()
                .name(request.getName())
                .type(request.getType())
                .price(request.getPrice())
                .type(request.getType())
                .magicProvider(request.getMagicProvider())
                .build();
    }

    public MagicArticle toEntityArticleUpdate(UpdateMagicArticleRequest request, UUID id) {
        return MagicArticle.builder()
                .id(id)
                .name(request.getName())
                .type(request.getType())
                .price(request.getPrice())
                .type(request.getType())
                .magicProvider(request.getMagicProvider())
                .build();
    }
    public MagicArticleResponse toDto(MagicArticle article){
        return MagicArticleResponse.builder()
                .name(article.getName())
                .type(article.getType())
                .price(article.getPrice())
                .type(article.getType())
                .magicProvider(article.getMagicProvider())
                .build();
    }

    public List<MagicArticleResponse> toDtoList(List<MagicArticle> books){
        return books.stream()
                .map(this::toDto)
                .toList();
    }
}
