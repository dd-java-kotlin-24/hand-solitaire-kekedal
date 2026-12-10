package edu.cnm.deepdive.handsolitaire.service

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import kotlin.random.Random

@Module
@InstallIn(SingletonComponent::class)
interface ServiceModule {

    @Binds
    @Singleton
    fun bindUserService(implementation: UserServiceImpl): UserService

    @Binds
    @Singleton
    fun bindGameService(implementation: GameServiceImpl): GameService

    companion object {

        @Provides
        fun provideRandom(): Random = Random.Default
    }
}
