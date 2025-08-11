/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 10/14/24, 12:48 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 10/14/24, 12:48 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.services

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.util.Log
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.bumptech.glide.Glide
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.MainActivity
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.google.gson.Gson
import java.util.concurrent.ExecutionException

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        remoteMessage.let {

            if (it.notification?.imageUrl != null) {
                showCustomNotificationWithImage(remoteMessage, it.notification?.imageUrl.toString())
            } else {
                showCustomNotification(remoteMessage)
            }
        }
    }

    private fun showCustomNotificationWithImage(data: RemoteMessage, imageUrl: String) {
        createNotificationChannel()

        val intent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)

        // Download the image
        val bitmap = getBitmapFromUrl(imageUrl)

        // Create BigPictureStyle with the image
        val bigPictureStyle = NotificationCompat.BigPictureStyle()
            .bigPicture(bitmap)

        val notificationBuilder = NotificationCompat.Builder(this, "your_channel_id")
            .setSmallIcon(R.mipmap.ic_launcher_round)
            .setContentTitle(data.notification?.title)
            .setContentText(data.notification?.body)
            .setStyle(bigPictureStyle)  // Set BigPictureStyle to notification
            .setContentIntent(pendingIntent)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        val notificationManager = NotificationManagerCompat.from(this)
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return
        }
        notificationManager.notify(1, notificationBuilder.build())
    }

    private fun getBitmapFromUrl(imageUrl: String): Bitmap? {
        return try {
            Glide.with(this)
                .asBitmap()
                .load(imageUrl)
                .submit()
                .get()
        } catch (e: InterruptedException) {
            e.printStackTrace()
            null
        } catch (e: ExecutionException) {
            e.printStackTrace()
            null
        }
    }


    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channelName = "Default Channel"
            val descriptionText = "Notification channel for default notifications"
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel("your_channel_id", channelName, importance).apply {
                description = descriptionText
            }
            val notificationManager: NotificationManager =
                getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }


    private fun showCustomNotification(data: RemoteMessage) {
        // Create the notification channel (required for Android O and above)
        createNotificationChannel()

        Log.d("FIREBAENOTIFIC", data.toString())
        val groupKey = "com.nextzen.cricketbuzz.GROUP_KEY"

        // Create an intent for the notification action button (opens MainActivity)
        val intent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(this, 0, intent,  PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)

        // Create a deep link intent
        val deepLinkIntent = Intent(Intent.ACTION_VIEW, Uri.parse("myapp://specificpage"))
        val deepLinkPendingIntent = PendingIntent.getActivity(this, 0, deepLinkIntent,  PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)

        // Build the individual notification
        val notificationBuilder = NotificationCompat.Builder(this, "fcm_default_channel")
            .setSmallIcon(R.mipmap.ic_launcher_round)  // Replace with your own icon
            .setContentTitle(data.notification?.title)
            .setContentText(data.notification?.body)
            .setContentIntent(pendingIntent)
            .setGroup(groupKey)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        // Build the group summary notification
        val groupBuilder = NotificationCompat.Builder(this,  "fcm_default_channel")
            .setSmallIcon(R.mipmap.ic_launcher_round)
            .setContentTitle("You have new messages")
            .setContentText("Expand to see details.")
            .setGroup(groupKey)
            .setGroupSummary(true)
            .setPriority(NotificationCompat.PRIORITY_HIGH)

        // Get the NotificationManager service
        val notificationManager = NotificationManagerCompat.from(this)

        // Notify the user
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {

            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return
        }
        notificationManager.notify(1, notificationBuilder.build())
        notificationManager.notify(0, groupBuilder.build())  // Notify the group summary
    }



    override fun onNewToken(token: String) {
        // Send the token to your server for targeting specific devices
    }
}