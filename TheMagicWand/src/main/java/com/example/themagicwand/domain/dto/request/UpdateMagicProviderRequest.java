package com.example.themagicwand.domain.dto.request;

import com.example.themagicwand.domain.entities.enums.Type;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateMagicProviderRequest {
    private String name;
    private Type type;
}
