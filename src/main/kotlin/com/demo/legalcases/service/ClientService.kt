package com.demo.legalcases.service

import com.demo.legalcases.domain.Client
import com.demo.legalcases.dto.ClientRequest
import com.demo.legalcases.dto.ClientResponse
import com.demo.legalcases.repository.CaseRepository
import com.demo.legalcases.repository.ClientRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class ClientService(
    private val clientRepository: ClientRepository,
    private val caseRepository: CaseRepository
) {
    fun getAll(lastName: String?): List<ClientResponse> {
        val clients = if (lastName != null) {
            clientRepository.findByLastNameContainingIgnoreCase(lastName)
        } else {
            clientRepository.findAll()
        }
        return clients.map { it.toResponse() }
    }

    fun getById(id: Long): ClientResponse =
        clientRepository.findByIdOrNull(id)?.toResponse()
            ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Client $id not found")

    fun create(request: ClientRequest): ClientResponse {
        if (clientRepository.findByEmail(request.email) != null) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "Email ${request.email} is already registered")
        }
        val client = Client(
            firstName = request.firstName,
            lastName = request.lastName,
            email = request.email,
            phone = request.phone,
            address = request.address
        )
        return clientRepository.save(client).toResponse()
    }

    private fun Client.toResponse() = ClientResponse(
        id = id,
        firstName = firstName,
        lastName = lastName,
        email = email,
        phone = phone,
        address = address,
        activeCaseCount = caseRepository.findByClientId(id).size
    )
}
