package org.example.magic_wand.repositories;

import org.example.magic_wand.domain.entities.MagicProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Repository
public interface ProviderRepository extends JpaRepository<MagicProvider, UUID> {
    Optional<MagicProvider> findById(UUID id);
    boolean existsByName(String name);
}