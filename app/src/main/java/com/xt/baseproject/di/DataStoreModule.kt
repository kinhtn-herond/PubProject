package com.xt.baseproject.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.xt.baseproject.data.local.datastore.AppDataStoreImpl
import com.xt.baseproject.data.local.datastore.PreferenceDataStoreImpl
import com.xt.baseproject.domain.datastore.AppDataStore
import com.xt.baseproject.domain.repository.PreferenceDataStore
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

const val APP_DATA_STORE = "app_prefs"
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = APP_DATA_STORE)

@Module
@InstallIn(SingletonComponent::class)
object DataStoreModule {

    @Provides
    @Singleton
    fun provideDataStore(@ApplicationContext context: Context): DataStore<Preferences> {
        return context.dataStore
    }

}

@Module
@InstallIn(SingletonComponent::class)
interface DataStoreBinds {

    @Binds
    @Singleton
    fun bindPreferenceDataStore(bind: PreferenceDataStoreImpl): PreferenceDataStore

    @Binds
    @Singleton
    fun bindAppDataStore(appDataStoreImpl: AppDataStoreImpl): AppDataStore
}
