/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/7/24, 3:13 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/7/24, 3:13 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz;

import static com.facebook.ads.AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CRASH_DEBUG_MODE;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.format.DateFormat;

import com.facebook.ads.AdSettings;
import com.facebook.ads.AudienceNetworkAds;
import com.google.android.gms.ads.MobileAds;
import com.google.firebase.FirebaseApp;


public class MvpApplication extends Application {


    public Context context = null;
    @SuppressLint("StaticFieldLeak")
    private static MvpApplication mInstance;
    private SharedPreferences preferences;

    @Override
    public void onCreate() {
        super.onCreate();

        mInstance = this;
        context=getApplicationContext();
        FirebaseApp.initializeApp(context);

        AudienceNetworkAds.initialize(this);

        AdSettings.setIntegrationErrorMode(INTEGRATION_ERROR_CRASH_DEBUG_MODE);
        AdSettings.setDebugBuild(false);
        AdSettings.setTestMode(false);

        new Thread(() -> MobileAds.initialize(this, initializationStatus -> {})).start();
    }

    private SharedPreferences sharedPreferences() {
        if (this.preferences == null) {
            this.preferences = getSharedPreferences("app_color", 0);
        }
        return this.preferences;
    }

    public String upColor() {
        return sharedPreferences().getString("up_color", "#486680");
    }

    public void setUpColor(String str) {
        sharedPreferences().edit().putString("up_color", str).apply();
    }

    public String downColor() {
        return sharedPreferences().getString("down_color", "#486680");
    }

    public void setDownColor(String str) {
        sharedPreferences().edit().putString("down_color", str).apply();
    }

    public static String convertDate(String dateInMilliseconds,String dateFormat) {
        return DateFormat.format(dateFormat, Long.parseLong(dateInMilliseconds)).toString();
    }

    public static synchronized MvpApplication getInstance() {
        return mInstance;
    }

    public static boolean isPackageExisted(Context context, String targetPackage){
        PackageManager pm=context.getPackageManager();
        try {
            PackageInfo info=pm.getPackageInfo(targetPackage,PackageManager.GET_META_DATA);
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
        return true;
    }


}
