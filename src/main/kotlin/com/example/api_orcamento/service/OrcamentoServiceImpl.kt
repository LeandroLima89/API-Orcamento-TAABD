package com.example.api_orcamento.service


import com.example.api_orcamento.model.Cliente
import com.example.api_orcamento.repository.OrcamentoRepository
import org.springframework.stereotype.Service

@Service
class OrcamentoServiceImpl(private val orcamentoRepository: OrcamentoRepository) : OrcamentoService {

    override fun getAll(): List<Cliente> = orcamentoRepository.findAll()

    override fun getById(id: Long): Cliente = orcamentoRepository.findById(id)
        .orElseThrow { NoSuchElementException("Cliente com id $id não encontrado") }

    override fun create(cliente: Cliente): Cliente = orcamentoRepository.save(cliente)

    override fun update(cliente: Cliente): String {
        if (!orcamentoRepository.existsById(cliente.id))
            return "Cliente não existe na base de dados"

        orcamentoRepository.save(cliente)
        return "Cliente id ${cliente.id} alterado com sucesso"
    }

    override fun delete(id: Long): String {
        if (!orcamentoRepository.existsById(id))
            return "Cliente não existe na base de dados"

        orcamentoRepository.deleteById(id)
        return "Cliente removido com sucesso!"
    }
}
