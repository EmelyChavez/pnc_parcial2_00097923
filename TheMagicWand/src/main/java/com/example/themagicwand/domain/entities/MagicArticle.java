package com.example.themagicwand.domain.entities;

import com.example.themagicwand.domain.entities.enums.Type;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Data
@Table(name = "magic_article")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MagicArticle {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column
    private Type type;

    @Column
    private BigDecimal price;

    @ManyToOne()
    @JoinColumn(name = "provider_id")
    private MagicProvider magicProvider;


}
