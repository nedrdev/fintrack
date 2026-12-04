package com.nedrdev.fintrack.repository;

import com.nedrdev.fintrack.model.Assinatura;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssinaturaRepository extends JpaRepository<Assinatura, Long> {
    List<Assinatura> findByAvisadoFalse();
}
