package com.example.projectstructure.domain.usecases

import com.example.projectstructure.domain.repositories.MyRepository
import javax.inject.Inject

class GetMyDataUseCase @Inject constructor(
    private val repository: MyRepository
) {
    suspend operator fun invoke(): String = repository.getData()
}
