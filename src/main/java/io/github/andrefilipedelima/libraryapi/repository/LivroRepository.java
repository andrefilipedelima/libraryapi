package io.github.andrefilipedelima.libraryapi.repository;

import io.github.andrefilipedelima.libraryapi.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LivroRepository extends JpaRepository<Livro, UUID> {
}
