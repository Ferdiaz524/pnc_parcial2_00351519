package org.example.magic_wand.domain.entities;

import jakarta.persistence.*;
import org.example.magic_wand.domain.entities.enums.Type;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MagicProvider {

    @Id
    @GeneratedValue(strategy =  GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column
    private Type type;

}
