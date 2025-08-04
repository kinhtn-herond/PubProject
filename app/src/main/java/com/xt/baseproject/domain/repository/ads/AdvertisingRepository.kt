package com.xt.baseproject.domain.repository.ads

interface AdvertisingRepository {
    suspend fun getAdvertisingId(): Result<String>
}
