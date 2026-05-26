package com.example.themagicwand.repositories;

import com.example.themagicwand.domain.entities.MagicArticle;
import com.example.themagicwand.domain.entities.MagicProvider;
import com.example.themagicwand.domain.entities.enums.Type;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface MagicArticleRepository extends JpaRepository<MagicArticle, UUID> {
    boolean existsByNameIgnoreCase(String name);

    List<MagicArticle> findByType(Type type);

    List<MagicArticle> findByMagicProvider(MagicProvider magicProvider);

    List<MagicArticle> findByPriceBefore(BigDecimal maxPrice);

}
