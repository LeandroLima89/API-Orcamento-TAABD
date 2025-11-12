package com.example.api_orcamento.model

import jakarta.persistence.*
import java.time.LocalDate
import jakarta.persistence.Id
import java.math.BigDecimal

@Entity
@Table(name = "OrcamentoDentario")
data class OrcamentoDentario(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    val cliente: Cliente,

    @Column(name = "data_orcamento", nullable = false)
    val dataOrcamento: LocalDate,

    @Column(columnDefinition = "TEXT")
    val descricao: String? = null,

    @Column(name = "valor_total", nullable = false, precision = 10, scale = 2)
    val valorTotal: BigDecimal = BigDecimal.ZERO,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    val status: StatusOrcamento = StatusOrcamento.PENDENTE
)

enum class StatusOrcamento {
    PENDENTE,
    APROVADO,
    REJEITADO
}