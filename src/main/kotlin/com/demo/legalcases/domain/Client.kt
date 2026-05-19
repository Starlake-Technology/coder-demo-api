package com.demo.legalcases.domain

import jakarta.persistence.*

@Entity
@Table(name = "clients")
class Client(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    var firstName: String,

    @Column(nullable = false)
    var lastName: String,

    @Column(unique = true, nullable = false)
    var email: String,

    var phone: String? = null,

    var address: String? = null,

    @OneToMany(mappedBy = "client", cascade = [CascadeType.ALL], fetch = FetchType.LAZY)
    val cases: MutableList<Case> = mutableListOf()
)
