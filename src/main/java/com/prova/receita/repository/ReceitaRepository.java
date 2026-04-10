package com.prova.receita.repository;

import com.prova.receita.model.Receita;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ReceitaRepository extends JpaRepository<Receita, Long> {
}
