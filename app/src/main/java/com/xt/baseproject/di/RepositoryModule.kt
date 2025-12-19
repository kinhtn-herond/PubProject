package com.xt.baseproject.di

import com.xt.baseproject.data.repository.ads.AdvertisingRepositoryImpl
import com.xt.baseproject.data.repository.analytics.AnalyticsRepositoryImpl
import com.xt.baseproject.data.repository.language.LanguageRepositoryImpl
import com.xt.baseproject.domain.repository.ads.AdvertisingRepository
import com.xt.baseproject.domain.repository.analytics.AnalyticsRepository
import com.xt.baseproject.domain.repository.language.LanguageRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {

    @Binds
    @Singleton
    fun bindAnalyticsRepository(
        analyticsRepositoryImpl: AnalyticsRepositoryImpl,
    ): AnalyticsRepository

    @Binds
    @Singleton
    fun bindAdvertisingRepository(advertisingRepositoryImpl: AdvertisingRepositoryImpl): AdvertisingRepository

    @Binds
    @Singleton
    fun bindLanguageRepository(repository: LanguageRepositoryImpl): LanguageRepository

}
