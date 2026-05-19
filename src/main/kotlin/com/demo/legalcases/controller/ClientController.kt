package com.demo.legalcases.controller

import com.demo.legalcases.dto.ClientRequest
import com.demo.legalcases.dto.ClientResponse
import com.demo.legalcases.service.ClientService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/clients")
class ClientController(private val clientService: ClientService) {

    @GetMapping
    fun getAll(@RequestParam lastName: String? = null): List<ClientResponse> =
        clientService.getAll(lastName)

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ClientResponse =
        clientService.getById(id)

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@Valid @RequestBody request: ClientRequest): ClientResponse =
        clientService.create(request)
}
