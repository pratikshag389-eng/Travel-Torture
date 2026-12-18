package com.example.data

import android.content.Context
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

class TripTortureRepository(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val moshi: Moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()
    private val adapter = moshi.adapter(PersistedStore::class.java)

    fun loadStore(): PersistedStore {
        val raw = prefs.getString(KEY_STORE, null) ?: return PersistedStore()
        return runCatching {
            adapter.fromJson(raw) ?: PersistedStore()
        }.getOrDefault(PersistedStore())
    }

    fun saveStore(store: PersistedStore) {
        val json = adapter.toJson(store)
        prefs.edit().putString(KEY_STORE, json).apply()
    }

    companion object {
        private const val PREFS_NAME = "trip_torture_local_store"
        private const val KEY_STORE = "persisted_store_v1"
    }
}
