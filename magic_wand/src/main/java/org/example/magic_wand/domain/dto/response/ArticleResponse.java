package org.example.magic_wand.domain.dto.response;

import jakarta.persistence.*;
import lombok.Data;
import org.example.magic_wand.domain.entities.MagicProvider;
import org.example.magic_wand.domain.entities.enums.Type;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class ArticleResponse {
    private UUID id;

    private String name;

    private Type type;

    private BigDecimal price;

    private MagicProvider provider;
}
