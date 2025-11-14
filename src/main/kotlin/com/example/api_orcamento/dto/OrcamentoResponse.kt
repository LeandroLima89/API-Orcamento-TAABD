package com.example.api_orcamento.dto

import com.example.api_orcamento.model.StatusOrcamento
import java.math.BigDecimal
import java.time.LocalDate

// data class para representar o orçamento na resposta da API
// Contém todos os dados necessários para exibir um orçamento ao cliente da API
data class OrcamentoResponse(
    val id: Long,
    val clienteId: Long,
    val clienteNome: String,
    val dataOrcamento: LocalDate,
    val descricao: String?,
    val valorTotal: BigDecimal,
    val status: StatusOrcamento
)
