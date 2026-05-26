package com.example.themagicwand.service;

import com.example.themagicwand.common.mappers.MagicProviderMapper;
import com.example.themagicwand.domain.dto.request.CreateMagicProviderRequest;
import com.example.themagicwand.domain.dto.request.UpdateMagicProviderRequest;
import com.example.themagicwand.domain.dto.response.MagicArticleResponse;
import com.example.themagicwand.domain.dto.response.MagicProviderResponse;
import com.example.themagicwand.domain.entities.MagicProvider;
import com.example.themagicwand.exceptions.ValidationException;
import com.example.themagicwand.repositories.MagicArticleRepository;
import com.example.themagicwand.repositories.MagicProviderRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MagicProviderService {
    private final MagicProviderRepository magicProviderRepository;
    private final MagicProviderMapper magicProviderMapper;

    @Transactional
    public MagicProviderResponse createProduct(CreateMagicProviderRequest request){

        if (request.getName() == null){
            throw new ValidationException("Name is required");
        }
        if (request.getType() == null){
            throw new ValidationException("Type is required");
        }
        return magicProviderMapper.toDto(
                magicProviderRepository.save(magicProviderMapper.toEntityCreate(request))
        );
    }

    public List<MagicProviderResponse> getAllProviders() {
        List<MagicProvider> specimens = magicProviderRepository.findAll();
        if (specimens.isEmpty())
            throw new EntityNotFoundException("No providers are registered in Hyrule");

        return specimens.stream()
                .map(magicProviderMapper::toDto)
                .collect(Collectors.toList());
    }


    public MagicProviderResponse getProvidertById(UUID id){
        return magicProviderMapper.toDto(
                magicProviderRepository.findById(id).orElseThrow(
                        ()-> new EntityNotFoundException("provider not found")
                )
        );
    }
    @Transactional
    public MagicProviderResponse updateProvider(UUID id, UpdateMagicProviderRequest request){
        this.getProvidertById(id);

        return magicProviderMapper.toDto(magicProviderRepository.save(magicProviderMapper.toEntityUpdate(request, id)));
    }

    @Transactional
    public MagicProviderResponse deleteProduct(UUID id){
        MagicProviderResponse existsProduct = this.getProvidertById(id);

        magicProviderRepository.deleteById(id);
        return existsProduct;
    }



}
