package com.example.themagicwand.domain.dto.request;

import com.example.themagicwand.domain.entities.MagicProvider;
import com.example.themagicwand.domain.entities.enums.Type;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateMagicArticleRequest {
    private String name;

    private Type type;

    @Positive(message = "Price greater than 0")
    private BigDecimal price;

    private MagicProvider magicProvider;
}
