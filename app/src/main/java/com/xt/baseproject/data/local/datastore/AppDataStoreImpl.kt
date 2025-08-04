package com.xt.baseproject.data.local.datastore

import com.xt.baseproject.domain.datastore.AppDataStore
import javax.inject.Inject

class AppDataStoreImpl
@Inject
constructor(
    private val prefDataStore: PreferenceDataStoreImpl
) : AppDataStore {
}
