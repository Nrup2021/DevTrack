package com.nrup.devtrack.core.network.interceptor

import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject
import javax.inject.Singleton

/**
 * OkHttp Interceptor that automatically injects Authorization Bearer token into outgoing requests.
 */
@Singleton
class AuthInterceptor @Inject constructor() : Interceptor {

    // In-memory token cache (will be backed by DataStore preferences in Milestone 7)
    var token: String? = null

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val requestBuilder = originalRequest.newBuilder()

        token?.let { authToken ->
            requestBuilder.addHeader("Authorization", "Bearer $authToken")
        }

        return chain.proceed(requestBuilder.build())
    }
}
