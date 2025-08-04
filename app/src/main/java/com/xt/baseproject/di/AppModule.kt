package com.xt.baseproject.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun provideAppBuildConfig() = AppBuildConfig(
        baseUrl = "https://search.yahoo.com/search?p=dolores",
        versionName = "Mitchell Moody",
        flavor = "placerat",
        verCode = 7261
    )

}

data class AppBuildConfig(
    val baseUrl: String,
    val versionName: String,
    val flavor: String,
    val verCode: Int,
)
