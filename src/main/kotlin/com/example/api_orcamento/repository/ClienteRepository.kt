package com.example.api_orcamento.repository

import com.example.api_orcamento.model.Cliente
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ClienteRepository : JpaRepository<Cliente, Long>

// Interface que herda de JpaRepository
// JpaRepository<Cliente, Long> significa:
// - Cliente: a entidade que este repository gerencia
// - Long: o tipo da chave primária da entidade
// JpaRepository já fornece métodos prontos como:
// - findAll() - buscar todos
// - findById() - buscar por ID
// - save() - salvar ou atualizar
// - deleteById() - deletar por ID
// - existsById() - verificar se existe