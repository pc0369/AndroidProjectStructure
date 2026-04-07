package com.example.projectstructure.di

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
abstract class UseCAseModule {
    /*
     @Binds
    abstract fun bindMyUseCase(
        myUseCaseImpl: MyUseCaseImpl
    ): MyUseCase
}
    * */
}