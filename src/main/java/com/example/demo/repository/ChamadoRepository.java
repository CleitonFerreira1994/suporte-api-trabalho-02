package com.example.demo.repository;

import com.example.demo.model.Chamado;
import com.example.demo.model.Prioridade;
import com.example.demo.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChamadoRepository extends JpaRepository<Chamado, String> {

    List<Chamado> findBySetorIgnoreCase(String setor);

    List<Chamado> findByPrioridade(Prioridade prioridade);

    List<Chamado> findByTituloContainingIgnoreCase(String texto);

    List<Chamado> findByPrioridadeAndStatusNot(Prioridade prioridade, Status status);

    long countByStatus(Status status);
}
