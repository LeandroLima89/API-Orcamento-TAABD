package com.example.api_orcamento.model

import jakarta.persistence.*
import java.time.LocalDate
import jakarta.persistence.Id
import java.math.BigDecimal

@Entity // Indica que essa classe é uma entidade. Será persistida no banco.
@Table(name = "OrcamentoDentario") // Define o nome da tabela no banco
data class OrcamentoDentario(

    //Atributos da tabela
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    // @ManyToOne indica um relacionamento muitos-para-um
    // Vários orçamentos podem pertencer a um cliente
    // FetchType.LAZY carrega o cliente apenas quando necessário (otimiza performance)
    @ManyToOne(fetch = FetchType.LAZY)

    // @JoinColumn especifica a coluna de chave estrangeira
    // nullable = false indica que todo orçamento DEVE ter um cliente
    @JoinColumn(name = "cliente_id", nullable = false)
    val cliente: Cliente,

    // nullable = false indica que este campo é obrigatório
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

// enum class define um conjunto fixo de valores possíveis
// Usado para garantir que o status só pode ser um destes três valores
enum class StatusOrcamento {
    PENDENTE,
    APROVADO,
    REJEITADO
}