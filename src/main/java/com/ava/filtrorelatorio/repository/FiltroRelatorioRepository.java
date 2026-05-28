package com.ava.filtrorelatorio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ava.filtrorelatorio.model.FiltroRelatorioModel;

@Repository
public interface FiltroRelatorioRepository extends JpaRepository<FiltroRelatorioModel, Integer> {

}