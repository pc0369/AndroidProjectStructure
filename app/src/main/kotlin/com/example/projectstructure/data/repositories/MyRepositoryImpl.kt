package com.example.projectstructure.data.repositories

import com.example.projectstructure.domain.repositories.MyRepository
import javax.inject.Inject

class MyRepositoryImpl @Inject constructor() : MyRepository {
    override suspend fun getData(): String = "Dummy Data"
}
