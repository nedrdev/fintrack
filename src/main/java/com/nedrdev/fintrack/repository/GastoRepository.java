package com.nedrdev.fintrack.repository;

import com.nedrdev.fintrack.model.Gasto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GastoRepository extends JpaRepository<Gasto, Long> {
    List<Gasto> findByPagoFalse();
}
