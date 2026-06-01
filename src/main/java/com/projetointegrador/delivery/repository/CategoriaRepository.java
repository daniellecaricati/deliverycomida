package com.projetointegrador.delivery.repository;

import com.projetointegrador.delivery.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    List<Categoria> findAllByDescricaoContainingIgnoreCase(String descricao);
}
