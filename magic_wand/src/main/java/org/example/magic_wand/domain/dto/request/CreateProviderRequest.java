package org.example.magic_wand.domain.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.magic_wand.domain.entities.enums.Type;

import java.util.List;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateProviderRequest {
    @NotBlank(message = "Provider name is required")
    private String name;

    @NotNull(message = "Type is required")
    private Type type;
}
