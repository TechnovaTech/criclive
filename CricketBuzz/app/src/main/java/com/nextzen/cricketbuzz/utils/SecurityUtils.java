/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 9/2/24, 6:08 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 9/2/24, 6:08 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.utils;

import android.os.Build;
import android.util.Log;

import com.nextzen.cricketbuzz.BuildConfig;

public class SecurityUtils {

    public static boolean isDebuggable() {
        return BuildConfig.DEBUG;
    }

    public static boolean isRunningOnEmulator() {
        return Build.FINGERPRINT.contains("generic") ||
                Build.MODEL.contains("Emulator") ||
                Build.MANUFACTURER.contains("Genymotion") ||
                (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) ||
                "google_sdk".equals(Build.PRODUCT);
    }

    public static void checkSecurity() {
        if (isDebuggable()) {
            Log.e("Security", "App is running in debug mode!");
            // Terminate or restrict access
        }

        if (isRunningOnEmulator()) {
            Log.e("Security", "App is running on an emulator!");
            // Terminate or restrict access
        }
    }
}
