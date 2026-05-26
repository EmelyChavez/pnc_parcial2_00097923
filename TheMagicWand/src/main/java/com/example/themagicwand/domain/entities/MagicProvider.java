package com.example.themagicwand.domain.entities;

import com.example.themagicwand.domain.entities.enums.Type;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Entity
@Data
@Table(name = "magic_provider")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MagicProvider {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column
    private Type type;

    @OneToMany(mappedBy = "magicProvider", cascade = CascadeType.ALL)
    private List<MagicArticle> magicArticles;
}
