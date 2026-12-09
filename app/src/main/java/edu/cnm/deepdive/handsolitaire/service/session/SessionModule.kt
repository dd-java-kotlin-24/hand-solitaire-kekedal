package edu.cnm.deepdive.handsolitaire.service.session

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import edu.cnm.deepdive.chat.client.service.session.SessionManager
import edu.cnm.deepdive.chat.client.service.session.SessionManagerImpl
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface SessionModule {

    @Binds
    @Singleton
    fun bindSessionManager(implementation: SessionManagerImpl): SessionManager
}
