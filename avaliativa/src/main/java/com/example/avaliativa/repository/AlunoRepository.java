
package com.example.avaliativa.repository;

import com.example.avaliativa.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}