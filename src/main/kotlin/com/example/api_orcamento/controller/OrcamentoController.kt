package com.example.api_orcamento.controller

import com.example.api_orcamento.model.Cliente
import com.example.api_orcamento.service.OrcamentoService
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api")
class OrcamentoController(private val orcamentoService: OrcamentoService) {

    @GetMapping("/cliente")
    fun getAll(): List<Cliente> = orcamentoService.getAll()

    @GetMapping("/cliente/{id}")
    fun getById(@PathVariable id: Long): Cliente = orcamentoService.getById(id)

    @PostMapping("/cliente")
    fun create(@RequestBody cliente: Cliente): Cliente = orcamentoService.create(cliente)

    @PutMapping("/cliente")
    fun update(@RequestBody cliente: Cliente): String = orcamentoService.update(cliente)

    @DeleteMapping("/cliente/{id}")
    fun delete(@PathVariable id: Long): String = orcamentoService.delete(id)
}
