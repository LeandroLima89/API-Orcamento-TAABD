package com.example.api_orcamento.repository

import com.example.api_orcamento.model.OrcamentoDentario
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface OrcamentoRepository : JpaRepository<OrcamentoDentario, Long>

// Interface que herda de JpaRepository para a entidade OrcamentoDentario
// Fornece automaticamente os métodos CRUD (Create, Read, Update, Delete)