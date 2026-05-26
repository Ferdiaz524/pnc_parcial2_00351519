package org.example.magic_wand.domain.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.magic_wand.domain.entities.enums.Type;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Data
@Table(name = "MagicArticle")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MagicArticle {
    @Id
    @GeneratedValue(strategy =  GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column
    private Type type;

    @Column
    private BigDecimal price;

    @ManyToOne
    @JoinColumn(name = "provider_id", nullable = false)
    private MagicProvider provider;

}
