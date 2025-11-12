package com.example.api_orcamento.service

import com.example.api_orcamento.dto.CriarOrcamentoRequest
import com.example.api_orcamento.dto.OrcamentoResponse
import com.example.api_orcamento.model.OrcamentoDentario
import org.springframework.stereotype.Service

@Service
interface OrcamentoDentarioService {
    fun getAll(): List<OrcamentoResponse>
    fun getById(id: Long): OrcamentoResponse
    fun create(request: CriarOrcamentoRequest): OrcamentoResponse
    fun update(orcamentoDentario: OrcamentoDentario): String
    fun delete(id: Long): String
}