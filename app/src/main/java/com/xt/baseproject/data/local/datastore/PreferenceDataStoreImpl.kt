package com.xt.baseproject.data.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.core.IOException
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import com.xt.baseproject.domain.repository.PreferenceDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import timber.log.Timber
import javax.inject.Inject

class PreferenceDataStoreImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>,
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

    override fun <T> get(key: Preferences.Key<T>, default: T): T = runBlocking(Dispatchers.IO) {
        // Read the value from the first snapshot of the data
        val preferences = dataStore.data.firstOrNull()
        return@runBlocking preferences?.get(key) ?: default
    }

    override fun <T> set(key: Preferences.Key<T>, value: T): Unit = runBlocking(Dispatchers.IO) {
        // Use the suspending 'edit' function to safely update the data
        dataStore.edit { prefs ->
            prefs[key] = value
        }
    }

    /**
     * A private, reusable, and robust helper to set a value in DataStore.
     * It includes centralized error handling for all write operations.
     * @param key The Preferences.Key for the value.
     * @param value The value to save.
     */
    override suspend fun <T> setValue(
        key: Preferences.Key<T>,
        value: T,
    ) {
        try {
            dataStore.edit { preferences ->
                preferences[key] = value
            }
        } catch (e: IOException) {
            Timber.e(e, "Error writing to DataStore for key: ${key.name}")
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

    // A private extension function to reuse the error handling logic.
    private fun Flow<Preferences>.handleErrors(): Flow<Preferences> {
        return this.catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
    }

}
