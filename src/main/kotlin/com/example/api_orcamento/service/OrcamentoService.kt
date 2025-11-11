package com.example.api_orcamento.service

import com.example.api_orcamento.model.Cliente
import org.springframework.stereotype.Service

@Service
interface OrcamentoService {
    fun getAll(): List<Cliente>
    fun getById(id: Long): Cliente
    fun create(cliente: Cliente): Cliente
    fun update(cliente: Cliente): String
    fun delete(id: Long): String
}