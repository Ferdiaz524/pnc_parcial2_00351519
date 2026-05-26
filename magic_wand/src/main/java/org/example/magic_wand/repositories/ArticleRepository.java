package org.example.magic_wand.repositories;

import org.example.magic_wand.domain.entities.MagicArticle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Repository
public interface ArticleRepository extends JpaRepository<MagicArticle, UUID> {
    Optional<MagicArticle> findById(UUID id);
    List<MagicArticle> findByprecioMax(BigDecimal precioMax);
    List<MagicArticle> findByDevAndClassification(BigDecimal precioMax, String category);
    List<MagicArticle> findByCategory(String category);
    Optional<MagicArticle> findByName(String name);

    Optional<MagicArticle> findByProveedorId(UUID ProveedorId);
    boolean existsByName(String name);
}