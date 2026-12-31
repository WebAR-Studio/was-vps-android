package com.arstudio.wasvps_sdk.data.model

import org.junit.Assert.assertEquals
import org.junit.Test

class CameraIntrinsicsTest {

    @Test
    fun `a 4 to 3 camera keeps its whole frame and its centre`() {
        val camera = CameraIntrinsics(1500f, 1504f, 724f, 956f, width = 1440, height = 1920)

        assertEquals(
            CameraIntrinsics(750f, 752f, 362f, 478f, width = 720, height = 960),
            camera.resizedTo(720, 960)
        )
    }

    @Test
    fun `a small camera image is described by the size of the photo`() {
        val camera = CameraIntrinsics(500f, 500f, 240f, 320f, width = 480, height = 640)

        assertEquals(
            CameraIntrinsics(750f, 750f, 360f, 480f, width = 720, height = 960),
            camera.resizedTo(720, 960)
        )
    }

    @Test
    fun `a 16 to 9 camera gives what it gave before`() {
        val camera = CameraIntrinsics(1400f, 1400f, 540f, 960f, width = 1080, height = 1920)

        assertEquals(
            CameraIntrinsics(700f, 700f, 270f, 480f, width = 540, height = 960),
            camera.resizedTo(540, 960)
        )
    }

    @Test
    fun `without a camera frame only the size is known`() {
        assertEquals(
            CameraIntrinsics(width = 540, height = 960),
            CameraIntrinsics.DEFAULT.resizedTo(540, 960)
        )
    }

}
