package com.xt.baseproject.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.core.IOException
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import com.xt.baseproject.domain.repository.PreferenceDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PreferenceDataStoreImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : PreferenceDataStore {

    override fun <T> flow(key: Preferences.Key<T>): Flow<T?> = dataStore.data
        .catch { exception ->
            // If we run into an IOException, emit empty preferences and continue
            // This is common when the file is not yet created
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                // For other exceptions, rethrow them
                throw exception
            }
        }.map { prefs ->
            prefs[key]
        }.distinctUntilChanged()

    override suspend fun <T> get(key: Preferences.Key<T>, default: T): T {
        // Read the value from the first snapshot of the data
        val preferences = dataStore.data.firstOrNull()
        return preferences?.get(key) ?: default
    }

    override suspend fun <T> set(key: Preferences.Key<T>, value: T) {
        // Use the suspending 'edit' function to safely update the data
        dataStore.edit { prefs ->
            prefs[key] = value
        }
    }

    override suspend fun <T> remove(key: Preferences.Key<T>) {
        dataStore.edit { prefs ->
            prefs.remove(key)
        }
    }

    override suspend fun clear() {
        dataStore.edit { it.clear() }
    }

}
