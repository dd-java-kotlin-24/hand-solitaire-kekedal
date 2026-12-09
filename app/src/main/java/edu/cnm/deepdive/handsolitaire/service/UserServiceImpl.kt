package edu.cnm.deepdive.handsolitaire.service

import android.app.Activity
import edu.cnm.deepdive.chat.client.service.session.SessionManager
import edu.cnm.deepdive.handsolitaire.model.entity.User
import jakarta.inject.Inject
import java.util.concurrent.CompletableFuture
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.future.future

class UserServiceImpl @Inject constructor(
    private val sessionManager: SessionManager,
) : UserService {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    override fun signIn(activity: Activity): CompletableFuture<User> =
        scope.future { sessionManager.signIn(activity) }

    override fun signOut(): CompletableFuture<Void?> =
        scope.future {
            sessionManager.signOut()
            null
        }
}
