package com.xt.baseproject.data.remote.config

import com.xt.baseproject.domain.datastore.AppDataStore
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject
import javax.inject.Singleton

/**
 * An OkHttp interceptor that adds common headers to every outgoing request.
 * This is primarily used to attach the user's authentication token.
 *
 * @property dataStore The data source for retrieving the auth token.
 */
@Singleton
class NetworkInterceptor @Inject constructor(
    dataStore: AppDataStore
) : Interceptor {

    /**
     * Intercepts the outgoing request to add the Authorization header if a token is available.
     *
     * @param chain The interceptor chain.
     * @return The response from the server.
     */
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request().newBuilder().apply {

        }.build()
        return chain.proceed(request)
    }
}
