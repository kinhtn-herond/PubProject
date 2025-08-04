package com.xt.baseproject.di

import com.xt.baseproject.di.anotation.ApplicationScope
import com.xt.baseproject.di.initializer.AdIdInitializer
import com.xt.baseproject.di.initializer.AppInitializer
import com.xt.baseproject.di.initializer.FirebaseInitializer
import com.xt.baseproject.di.initializer.TimberInitializer
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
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

    @ApplicationScope
    @Provides
    @Singleton
    fun providesApplicationScope() = CoroutineScope(SupervisorJob())

}

@Module
@InstallIn(SingletonComponent::class)
abstract class InitializerModule {

    @Binds
    @IntoSet
    abstract fun provideFirebaseInitializer(initializer: FirebaseInitializer): AppInitializer

    @Binds
    @IntoSet
    abstract fun provideTimberInitializer(initializer: TimberInitializer): AppInitializer

    @Binds
    @IntoSet
    abstract fun provideAdIdInitializer(initializer: AdIdInitializer): AppInitializer
}

data class AppBuildConfig(
    val baseUrl: String,
    val versionName: String,
    val flavor: String,
    val verCode: Int,
)
