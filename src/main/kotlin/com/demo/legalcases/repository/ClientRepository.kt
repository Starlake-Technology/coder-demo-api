package com.demo.legalcases.repository

import com.demo.legalcases.domain.Client
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ClientRepository : JpaRepository<Client, Long> {
    fun findByEmail(email: String): Client?
    fun findByLastNameContainingIgnoreCase(lastName: String): List<Client>
}
