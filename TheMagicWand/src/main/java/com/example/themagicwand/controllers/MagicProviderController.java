package com.example.themagicwand.controllers;


import com.example.themagicwand.domain.dto.request.CreateMagicProviderRequest;
import com.example.themagicwand.domain.dto.request.UpdateMagicProviderRequest;
import com.example.themagicwand.domain.dto.response.GeneralResponse;
import com.example.themagicwand.domain.dto.response.MagicProviderResponse;
import com.example.themagicwand.service.MagicProviderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("api/provider")
@RequiredArgsConstructor
public class MagicProviderController {
    public final MagicProviderService magicProviderService;

    @PostMapping()
    public ResponseEntity<GeneralResponse> createProvider(@RequestBody CreateMagicProviderRequest product) {
        return buildResponse(
                "Provider created",
                HttpStatus.OK,
                magicProviderService.createProduct(product)
        );
    }

    @GetMapping()
    public ResponseEntity<GeneralResponse> getAllProducts() {
        return buildResponse(
                "Provider found",
                HttpStatus.OK,
                magicProviderService.getAllProviders()
        );

    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneralResponse> getProductById(@PathVariable UUID id) {
        return buildResponse(
                "Provider found",
                HttpStatus.OK,
                magicProviderService.getProvidertById(id)

        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneralResponse> updateProducts(@RequestBody UpdateMagicProviderRequest product, @PathVariable UUID id) {
        magicProviderService.updateProvider(id, product);

        return buildResponse(
                "Product created",
                HttpStatus.OK,
                null
        );
    }

    @DeleteMapping("{id}")
    public ResponseEntity<GeneralResponse> deleteProduct(@PathVariable UUID id) {
        return buildResponse(
                "Product deleted",
                HttpStatus.OK,
                magicProviderService.deleteProduct(id)
        );
    }
    public ResponseEntity<GeneralResponse> buildResponse(String message, HttpStatus status, Object data){
        String uri = ServletUriComponentsBuilder.fromCurrentRequestUri().build().getPath(); //devolver path que consulte
        return ResponseEntity.status(status)
                .body(GeneralResponse.builder()
                        .uri(uri)
                        .message(message)
                        .status(status.value())
                        .time(LocalDateTime.now())
                        .data(data)
                        .build());
    }

}