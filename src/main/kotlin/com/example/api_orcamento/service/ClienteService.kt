package com.example.api_orcamento.service

import com.example.api_orcamento.model.Cliente
import org.springframework.stereotype.Service

// Indica que contém lógica de negócio da aplicação
// A implementação real estará em ClienteServiceImpl

@Service

// Interface que define o contrato (assinatura dos métodos) do serviço de Cliente
interface ClienteService {
    fun getAll(): List<Cliente>
    fun getById(id: Long): Cliente
    fun create(cliente: Cliente): Cliente
    fun update(cliente: Cliente): String
    fun delete(id: Long): String
}