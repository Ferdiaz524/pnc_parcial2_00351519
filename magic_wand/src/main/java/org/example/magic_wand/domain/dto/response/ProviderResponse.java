package org.example.magic_wand.domain.dto.response;

import jakarta.persistence.*;
import org.example.magic_wand.domain.entities.enums.Type;

import java.util.UUID;

public class ProviderResponse {

    private UUID id;

    private String name;
    private Type type;
}
