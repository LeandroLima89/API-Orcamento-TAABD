package com.example.api_orcamento.service.implementation

import com.example.api_orcamento.dto.CriarOrcamentoRequest
import com.example.api_orcamento.dto.OrcamentoResponse
import com.example.api_orcamento.model.OrcamentoDentario
import com.example.api_orcamento.repository.ClienteRepository
import com.example.api_orcamento.repository.OrcamentoRepository
import com.example.api_orcamento.service.OrcamentoDentarioService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional


// Classe que implementa a interface OrcamentoDentarioService

@Service
class OrcamentoDentarioServiceImpl(
    private val orcamentoRepository: OrcamentoRepository,
    private val clienteRepository: ClienteRepository
) : OrcamentoDentarioService {

    @Transactional
    override fun create(request: CriarOrcamentoRequest): OrcamentoResponse {
        // Busca o cliente pelo ID
        val cliente = clienteRepository.findById(request.clienteId)
            .orElseThrow { IllegalArgumentException("Cliente não encontrado com ID: ${request.clienteId}") }

        // Cria o orçamento
        val orcamento = OrcamentoDentario(
            cliente = cliente,
            dataOrcamento = request.dataOrcamento,
            descricao = request.descricao,
            valorTotal = request.valorTotal,
            status = request.status
        )

        val salvo = orcamentoRepository.save(orcamento)

        return toResponse(salvo)
    }

    override fun getAll(): List<OrcamentoResponse> {
        return orcamentoRepository.findAll().map { toResponse(it) }
    }

    override fun getById(id: Long): OrcamentoResponse {
        val orcamento = orcamentoRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Orçamento não encontrado com ID: $id") }
        return toResponse(orcamento)
    }

    override fun update(orcamentoDentario: OrcamentoDentario): String {
        if (!orcamentoRepository.existsById(orcamentoDentario.id)) {
            throw IllegalArgumentException("Orçamento não encontrado com ID: ${orcamentoDentario.id}")
        }
        orcamentoRepository.save(orcamentoDentario)
        return "Orçamento atualizado com sucesso"
    }

    override fun delete(id: Long): String {
        if (!orcamentoRepository.existsById(id)) {
            throw IllegalArgumentException("Orçamento não encontrado com ID: $id")
        }
        orcamentoRepository.deleteById(id)
        return "Orçamento deletado com sucesso"
    }

    // Método privado auxiliar para converter entidade em DTO
    private fun toResponse(orcamento: OrcamentoDentario): OrcamentoResponse {
        return OrcamentoResponse(
            id = orcamento.id,
            clienteId = orcamento.cliente.id,
            clienteNome = orcamento.cliente.nome,
            dataOrcamento = orcamento.dataOrcamento,
            descricao = orcamento.descricao,
            valorTotal = orcamento.valorTotal,
            status = orcamento.status
        )
    }
}
