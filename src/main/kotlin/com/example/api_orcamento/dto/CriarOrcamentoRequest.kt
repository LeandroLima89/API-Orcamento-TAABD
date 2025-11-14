package com.example.api_orcamento.dto

import com.example.api_orcamento.model.StatusOrcamento
import java.math.BigDecimal
import java.time.LocalDate


// data class é uma classe Kotlin otimizada para armazenar dados
// representa os dados recebidos na requisição de criação de orçamento
data class CriarOrcamentoRequest(
    val clienteId: Long,
    val dataOrcamento: LocalDate,
    val descricao: String? = null,
    val valorTotal: BigDecimal,
    val status: StatusOrcamento = StatusOrcamento.PENDENTE
)
