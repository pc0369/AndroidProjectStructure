package com.example.projectstructure.domain.repositories

interface MyRepository {
    suspend fun getData(): String
}
