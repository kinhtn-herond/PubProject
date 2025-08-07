package com.xt.baseproject.domain.repository

import androidx.datastore.preferences.core.Preferences
import kotlinx.coroutines.flow.Flow

interface PreferenceDataStore {
    /**
     * Reads a value as a Flow, which emits new values whenever the preference changes.
     */
    fun <T> flow(key: Preferences.Key<T>): Flow<T?>

    /**
     * Reads a single value from DataStore.
     * This is a suspend function to perform I/O asynchronously.
     */
    fun <T> get(key: Preferences.Key<T>, default: T): T

    /**
     * Writes a value to DataStore.
     * This is a suspend function to perform I/O asynchronously.
     */
    fun <T> set(key: Preferences.Key<T>, value: T)

    suspend fun <T> setValue(key: Preferences.Key<T>, value: T)

    /**
     * Removes a key from DataStore.
     * This is a suspend function to perform I/O asynchronously.
     */
    suspend fun <T> remove(key: Preferences.Key<T>)

    /**
     * Clears all preferences.
     * This is a suspend function to perform I/O asynchronously.
     */
    suspend fun clear()
}
