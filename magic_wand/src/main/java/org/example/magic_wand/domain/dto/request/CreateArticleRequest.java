package org.example.magic_wand.domain.dto.request;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.magic_wand.domain.entities.MagicProvider;
import org.example.magic_wand.domain.entities.enums.Type;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateArticleRequest {

    @NotBlank(message = "The product name cannot be empty")
    private String name;

    @NotNull(message = "Type is required")
    private Type type;

    @NotNull(message = "Price is required")
    @Positive(message = "Price has to be greater than 0")
    private BigDecimal price;

    @NotNull(message = "Provider is required")
    private MagicProvider provider;
}

