package com.example.themagicwand.common.mappers;

import com.example.themagicwand.domain.dto.request.CreateMagicProviderRequest;
import com.example.themagicwand.domain.dto.request.UpdateMagicArticleRequest;
import com.example.themagicwand.domain.dto.request.UpdateMagicProviderRequest;
import com.example.themagicwand.domain.dto.response.MagicProviderResponse;
import com.example.themagicwand.domain.entities.MagicProvider;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class MagicProviderMapper {
    public MagicProvider toEntityCreate(CreateMagicProviderRequest request) {
        return MagicProvider.builder()
                .name(request.getName())
                .type(request.getType())
                .build();
    }

    public MagicProvider toEntityUpdate(UpdateMagicProviderRequest request, UUID id) {
        return MagicProvider.builder()
                .id(id)
                .name(request.getName())
                .type(request.getType())
                .build();
    }
    public MagicProviderResponse toDto(MagicProvider provider){
        return MagicProviderResponse.builder()
                .id(provider.getId())
                .name(provider.getName())
                .type(provider.getType())
                .build();
    }
}
