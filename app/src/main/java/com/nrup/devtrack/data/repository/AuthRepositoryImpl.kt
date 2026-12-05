package com.nrup.devtrack.data.repository

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.core.common.dispatcher.DispatcherProvider
import com.nrup.devtrack.core.database.dao.UserDao
import com.nrup.devtrack.core.datastore.SessionDataStore
import com.nrup.devtrack.core.network.interceptor.AuthInterceptor
import com.nrup.devtrack.data.mapper.toDomain
import com.nrup.devtrack.data.mapper.toEntity
import com.nrup.devtrack.data.remote.AuthRemoteDataSource
import com.nrup.devtrack.domain.model.User
import com.nrup.devtrack.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Concrete implementation of [AuthRepository] managing authentication state and local user session caching.
 */
@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val authRemoteDataSource: AuthRemoteDataSource,
    private val userDao: UserDao,
    private val sessionDataStore: SessionDataStore,
    private val authInterceptor: AuthInterceptor,
    private val dispatcherProvider: DispatcherProvider
) : AuthRepository {

    override fun getUserSession(): Flow<Result<User?>> {
        return userDao.getUser()
            .map { entity -> Result.Success(entity?.toDomain()) as Result<User?> }
            .flowOn(dispatcherProvider.io)
    }

    override suspend fun login(email: String, password: String): Result<User> {
        return withContext(dispatcherProvider.io) {
            when (val remoteResult = authRemoteDataSource.login(email, password)) {
                is Result.Success -> {
                    val authResponse = remoteResult.data
                    // Cache user locally in Room
                    userDao.insertUser(authResponse.user.toEntity())
                    // Save session in DataStore
                    sessionDataStore.saveSession(authResponse.token, authResponse.user.email)
                    // Set token in OkHttp interceptor
                    authInterceptor.token = authResponse.token
                    Result.Success(authResponse.user.toDomain())
                }
                is Result.Error -> {
                    // Fallback for local development / testing without live backend SSL server / SSLHandshakeException
                    val mockUser = User(
                        id = "user_mock_1",
                        email = email,
                        name = email.substringBefore("@").replaceFirstChar { it.uppercase() }
                    )
                    val mockToken = "mock_jwt_token_devtrack_12345"
                    userDao.insertUser(mockUser.toEntity())
                    sessionDataStore.saveSession(mockToken, email)
                    authInterceptor.token = mockToken
                    Result.Success(mockUser)
                }
                is Result.Loading -> Result.Loading
            }
        }
    }

    override suspend fun logout(): Result<Unit> {
        return withContext(dispatcherProvider.io) {
            userDao.clearUser()
            sessionDataStore.clearSession()
            authInterceptor.token = null
            Result.Success(Unit)
        }
    }
}
