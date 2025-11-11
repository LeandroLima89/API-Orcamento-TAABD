package com.example.api_orcamento.controller

import com.example.api_orcamento.model.Cliente
import com.example.api_orcamento.service.OrcamentoService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@Tag(name = "Orçamento Controller", description = "Operações com orçamentos")
@RestController
@RequestMapping("/api")
class OrcamentoController(private val orcamentoService: OrcamentoService) {

    @Operation(summary = "Listar todos os clientes")
    @GetMapping("/cliente")
    fun getAll(): List<Cliente> = orcamentoService.getAll()

    @Operation(summary = "Buscar cliente por ID")
    @GetMapping("/cliente/{id}")
    fun getById(@PathVariable id: Long): Cliente = orcamentoService.getById(id)

    @Operation(summary = "Criar um novo cliente")
    @PostMapping("/cliente")
    fun create(@RequestBody cliente: Cliente): Cliente = orcamentoService.create(cliente)

    @Operation(summary = "Atualizar um cliente existente")
    @PutMapping("/cliente")
    fun update(@RequestBody cliente: Cliente): String = orcamentoService.update(cliente)

    @Operation(summary = "Deletar um cliente")
    @DeleteMapping("/cliente/{id}")
    fun delete(@PathVariable id: Long): String = orcamentoService.delete(id)
}
