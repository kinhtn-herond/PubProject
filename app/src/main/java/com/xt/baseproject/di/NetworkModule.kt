package com.xt.baseproject.di

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import com.xt.baseproject.BuildConfig
import com.xt.baseproject.data.remote.config.NetworkInterceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

/**
 * Hilt module that provides network related instances.
 */
@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val TIMEOUT_SECONDS = 30L

    /**
     * Provides a singleton Moshi instance.
     * Moshi is a modern JSON library for Android, Java and Kotlin.
     * It includes KotlinJsonAdapterFactory for reflection-based support of Kotlin classes.
     *
     * @return A configured [Moshi] instance.
     */
    @Singleton
    @Provides
    fun provideMoshi(): Moshi {
        return Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
    }

    /**
     * Provides an [HttpLoggingInterceptor] instance.
     * The logging level is set to BODY for debug builds and NONE for release builds
     * to prevent sensitive data from being logged in production.
     *
     * @return A configured [HttpLoggingInterceptor].
     */
    @Singleton
    @Provides
    fun provideHttpLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = if (BuildConfig.DEBUG) {
                HttpLoggingInterceptor.Level.BODY
            } else {
                HttpLoggingInterceptor.Level.NONE
            }
        }
    }

    /**
     * Provides a singleton OkHttpClient instance.
     * This client is configured with necessary interceptors, timeouts, and other settings.
     *
     * @param loggingInterceptor The interceptor for logging network requests and responses.
     * @param networkInterceptor A custom interceptor, e.g., for adding auth headers.
     * @return A configured [OkHttpClient].
     */
    @Singleton
    @Provides
    fun provideOkHttp(
        loggingInterceptor: HttpLoggingInterceptor,
        networkInterceptor: NetworkInterceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(networkInterceptor)
            .addInterceptor(loggingInterceptor)
            .connectTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .readTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .writeTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
            .build()
    }

    /**
     * Provides a singleton Retrofit instance.
     * Retrofit turns your HTTP API into a Kotlin interface.
     *
     * @param okHttpClient The [OkHttpClient] to be used by Retrofit.
     * @param moshi The [Moshi] instance for JSON serialization and deserialization.
     * @return A configured [Retrofit] instance.
     */
    @Singleton
    @Provides
    fun provideRetrofit(
        okHttpClient: OkHttpClient,
        moshi: Moshi
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl("base_url") // Provide the base URL from a secure source like BuildConfig.
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
    }

}
