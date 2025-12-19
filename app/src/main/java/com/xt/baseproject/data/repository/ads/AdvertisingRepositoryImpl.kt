package com.xt.baseproject.data.repository.ads

import android.annotation.SuppressLint
import android.content.Context
import com.google.android.gms.ads.identifier.AdvertisingIdClient
import com.xt.baseproject.di.anotation.IoDispatcher
import com.xt.baseproject.domain.repository.ads.AdvertisingRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AdvertisingRepositoryImpl
@Inject
constructor(
    @ApplicationContext
    private val context: Context,
    @IoDispatcher
    private val ioDispatcher: CoroutineDispatcher,
) : AdvertisingRepository {

    /**
     * Asynchronously retrieves the Google Advertising ID.
     * This function must be called from a coroutine.
     *
     * @return Result.Success<String> containing the ID, or Result.Error with an exception.
     */
    @SuppressLint("AdvertisingIdPolicy")
    override suspend fun getAdvertisingId(): Result<String> =
        // Switch to the IO dispatcher for network/disk operations.
        withContext(ioDispatcher) {
            try {
                // Get the advertising info object. This call can throw exceptions.
                val adInfo = AdvertisingIdClient.getAdvertisingIdInfo(context)

                val id = adInfo.id
                if (id.isNullOrBlank()) {
                    Result.failure(Exception("Advertising ID is null or user has opted out."))
                } else {
                    Result.success(id)
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }

}
