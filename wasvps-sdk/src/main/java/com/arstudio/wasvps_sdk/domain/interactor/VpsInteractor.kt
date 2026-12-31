package com.arstudio.wasvps_sdk.domain.interactor

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import com.arstudio.wasvps_sdk.data.model.CameraIntrinsics
import com.arstudio.wasvps_sdk.data.repository.IPrefsRepository
import com.arstudio.wasvps_sdk.data.repository.IWASVPSRepository
import com.arstudio.wasvps_sdk.domain.model.*
import com.arstudio.wasvps_sdk.util.Constant.MATRIX_ROTATE
import com.arstudio.wasvps_sdk.util.Constant.PHOTO_HEIGHT
import com.arstudio.wasvps_sdk.util.Constant.QUALITY
import com.arstudio.wasvps_sdk.util.TimestampUtil
import com.arstudio.wasvps_sdk.util.toGrayscale
import java.io.ByteArrayOutputStream

internal class WASVPSInteractor(
    private val vpsRepository: IWASVPSRepository,
    private val prefsRepository: IPrefsRepository
) : IWASVPSInteractor {

    override suspend fun prepareWASVPSLocationModel(
        locationIds: Array<String>,
        source: ByteArray,
        sessionId: String,
        cameraPose: NodePoseModel,
        gpsLocation: GpsLocationModel?,
        compass: CompassModel,
        cameraIntrinsics: CameraIntrinsics
    ): WASVPSLocationModel {
        val photo = createPhoto(source)

        return WASVPSLocationModel(
            locationIds = locationIds,
            sessionId = sessionId,
            userId = prefsRepository.getUserId(),
            timestamp = TimestampUtil.getTimestampInSec(),
            gpsLocation = gpsLocation,
            compass = compass,
            trackingPose = cameraPose,
            byteArray = photo.toJpgByteArray(),
            cameraIntrinsics = cameraIntrinsics.resizedTo(photo.width, photo.height)
        )
    }

    override suspend fun calculateNodePose(
        url: String,
        apiKey: String,
        vpsLocationModel: WASVPSLocationModel
    ): LocalizationModel? =
        vpsRepository.requestLocalization(url, apiKey, vpsLocationModel)

    override fun destroy() {
        // No-op
    }

    /**
     * The whole landscape camera frame turned to portrait, [PHOTO_HEIGHT] high. Its width follows
     * the camera: 720 for 4:3, 540 for 16:9.
     */
    private fun createPhoto(cameraJpg: ByteArray): Bitmap {
        val source = BitmapFactory.decodeByteArray(cameraJpg, 0, cameraJpg.size)
        val scale = PHOTO_HEIGHT.toFloat() / source.width

        val matrix = Matrix()
            .apply {
                postRotate(MATRIX_ROTATE)
                postScale(scale, scale)
            }
        return Bitmap.createBitmap(source, 0, 0, source.width, source.height, matrix, true)
            .toGrayscale()
    }

    private fun Bitmap.toJpgByteArray(): ByteArray =
        ByteArrayOutputStream().use { stream ->
            compress(Bitmap.CompressFormat.JPEG, QUALITY, stream)
            stream.toByteArray()
        }
}
