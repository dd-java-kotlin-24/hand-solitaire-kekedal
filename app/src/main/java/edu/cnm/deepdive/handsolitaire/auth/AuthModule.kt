package edu.cnm.deepdive.handsolitaire.model.service.auth

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import edu.cnm.deepdive.handsolitaire.auth.AuthRepository
import edu.cnm.deepdive.handsolitaire.auth.GoogleAuthRepository
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface AuthModule {

    @Binds
    @Singleton
    fun bindAuthRepository(implementation: GoogleAuthRepository): AuthRepository

    @Binds
    @Singleton
    fun bindTokenParser(implementation: GoogleTokenParser): TokenParser

}