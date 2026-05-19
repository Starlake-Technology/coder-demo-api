package com.demo.legalcases.service

import com.demo.legalcases.domain.Case
import com.demo.legalcases.domain.CaseStatus
import com.demo.legalcases.domain.CaseType
import com.demo.legalcases.dto.CaseRequest
import com.demo.legalcases.dto.CaseResponse
import com.demo.legalcases.repository.CaseRepository
import com.demo.legalcases.repository.ClientRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import java.time.LocalDate

@Service
class CaseService(
    private val caseRepository: CaseRepository,
    private val clientRepository: ClientRepository
) {
    fun getAll(status: CaseStatus?, caseType: CaseType?): List<CaseResponse> {
        val cases = when {
            status != null -> caseRepository.findByStatus(status)
            caseType != null -> caseRepository.findByCaseType(caseType)
            else -> caseRepository.findAll()
        }
        return cases.map { it.toResponse() }
    }

    fun getById(id: Long): CaseResponse =
        caseRepository.findByIdOrNull(id)?.toResponse()
            ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Case $id not found")

    fun create(request: CaseRequest): CaseResponse {
        if (caseRepository.existsByCaseNumber(request.caseNumber)) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "Case number ${request.caseNumber} already exists")
        }
        val client = request.clientId?.let {
            clientRepository.findByIdOrNull(it)
                ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Client $it not found")
        }
        val case = Case(
            caseNumber = request.caseNumber,
            title = request.title,
            description = request.description,
            caseType = request.caseType,
            client = client
        )
        return caseRepository.save(case).toResponse()
    }

    fun updateStatus(id: Long, status: CaseStatus): CaseResponse {
        val case = caseRepository.findByIdOrNull(id)
            ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Case $id not found")
        case.status = status
        if (status == CaseStatus.CLOSED || status == CaseStatus.DISMISSED) {
            case.closedDate = LocalDate.now()
        }
        return caseRepository.save(case).toResponse()
    }

    private fun Case.toResponse() = CaseResponse(
        id = id,
        caseNumber = caseNumber,
        title = title,
        description = description,
        status = status,
        caseType = caseType,
        openedDate = openedDate,
        closedDate = closedDate,
        clientName = client?.let { "${it.firstName} ${it.lastName}" }
    )
}
