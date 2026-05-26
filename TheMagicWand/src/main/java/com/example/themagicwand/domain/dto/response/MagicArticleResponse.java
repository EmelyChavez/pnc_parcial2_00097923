package com.example.themagicwand.domain.dto.response;

import com.example.themagicwand.domain.entities.MagicProvider;
import com.example.themagicwand.domain.entities.enums.Type;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MagicArticleResponse {
    private UUID id;
    private String name;
    private Type type;
    private BigDecimal price;
    private MagicProvider magicProvider;
}
