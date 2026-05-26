package com.example.themagicwand.service;

import com.example.themagicwand.common.mappers.MagicArticleMapper;
import com.example.themagicwand.domain.dto.request.CreateMagicArticleRequest;
import com.example.themagicwand.domain.dto.request.CreateMagicProviderRequest;
import com.example.themagicwand.domain.dto.response.MagicArticleResponse;
import com.example.themagicwand.domain.dto.response.MagicProviderResponse;
import com.example.themagicwand.exceptions.BusinessRuleException;
import com.example.themagicwand.exceptions.ValidationException;
import com.example.themagicwand.repositories.MagicArticleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MagicArticleService {
    private final MagicArticleRepository magicArticleRepository;
    private final MagicArticleMapper magicArticleMapper;
    @Transactional
    public MagicArticleResponse createProduct(CreateMagicArticleRequest request){
        if (magicArticleRepository.existsByNameIgnoreCase(request.getName())){
            throw new BusinessRuleException("Product name already exists");
        }
        if (request.getPrice().doubleValue() <=0){
            throw new BusinessRuleException("Price cannot be minor than cero");
        }

        return magicArticleMapper.toDto(
                magicArticleRepository.save(magicArticleMapper.toEntityArticleCreate(request))
        );
    }
}
