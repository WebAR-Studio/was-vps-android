package com.arstudio.wasvps_sdk.data.api

import com.squareup.moshi.Moshi
import okhttp3.OkHttpClient
import org.junit.Assert.assertNotSame
import org.junit.Assert.assertSame
import org.junit.Test

class WASVPSApiManagerTest {

    private val manager = WASVPSApiManager(OkHttpClient(), Moshi.Builder().build())

    @Test
    fun `a new API key gets its own client`() {
        val first = manager.getWASVPSApi(URL, "first")

        assertSame(first, manager.getWASVPSApi(URL, "first"))
        assertNotSame(first, manager.getWASVPSApi(URL, "second"))
    }

    private companion object {
        const val URL = "https://example.com/"
    }

}
