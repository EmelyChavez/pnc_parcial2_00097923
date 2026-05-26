package com.example.themagicwand.repositories;

import com.example.themagicwand.domain.entities.MagicProvider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MagicProviderRepository extends JpaRepository<MagicProvider, UUID> {
}
