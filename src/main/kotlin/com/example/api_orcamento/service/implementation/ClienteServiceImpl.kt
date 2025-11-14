package com.example.api_orcamento.service.implementation


import com.example.api_orcamento.model.Cliente
import com.example.api_orcamento.repository.ClienteRepository
import com.example.api_orcamento.service.ClienteService
import org.springframework.stereotype.Service

// Classe que implementa a interface ClienteService
// Recebe o ClienteRepository via injeção de dependência no construtor
// ClienteService indica que esta classe implementa todos os métodos da interface
// existsById retorna true ou false

@Service
class ClienteServiceImpl(private val clienteRepository: ClienteRepository) : ClienteService {

    // Implementação dos métodos

    override fun getAll(): List<Cliente> = clienteRepository.findAll()

    override fun getById(id: Long): Cliente = clienteRepository.findById(id)
        .orElseThrow { NoSuchElementException("Cliente com id $id não encontrado") }

    override fun create(cliente: Cliente): Cliente = clienteRepository.save(cliente)

    override fun update(cliente: Cliente): String {
        if (!clienteRepository.existsById(cliente.id))
            return "Cliente não existe na base de dados"

        clienteRepository.save(cliente)
        return "Cliente id ${cliente.id} alterado com sucesso"
    }

    override fun delete(id: Long): String {
        if (!clienteRepository.existsById(id))
            return "Cliente não existe na base de dados"

        clienteRepository.deleteById(id)
        return "Cliente removido com sucesso!"
    }
}
