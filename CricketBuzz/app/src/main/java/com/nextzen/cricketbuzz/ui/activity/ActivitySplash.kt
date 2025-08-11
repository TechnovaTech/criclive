/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/7/24, 4:31 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/7/24, 4:10 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.activity

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.data.local.SharedHelper.getNightMode
import com.nextzen.cricketbuzz.data.local.SharedHelper.putKey
import com.nextzen.cricketbuzz.shared.Constants
import com.google.android.gms.tasks.Task
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import es.dmoral.toasty.Toasty

class ActivitySplash : AppCompatActivity() {
    /*
    @Override
    public ActivitySplashBinding getViewBinding() {
        return ActivitySplashBinding.inflate(getLayoutInflater());
    }*/
    @SuppressLint("InlinedApi")
    override fun onCreate(savedInstanceState: Bundle?)  {
        if (getNightMode(this) == 0) {
            window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        } else if (getNightMode(this) == 1) {
            window.decorView.systemUiVisibility = 0
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        }
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val mFirebaseRemoteConfig = FirebaseRemoteConfig.getInstance()
        val configSettings = FirebaseRemoteConfigSettings.Builder()
            .setMinimumFetchIntervalInSeconds(3600)
            .build()
        mFirebaseRemoteConfig.setConfigSettingsAsync(configSettings)
        mFirebaseRemoteConfig.setDefaultsAsync(R.xml.remote_config_defaults)
        mFirebaseRemoteConfig.fetchAndActivate()
            .addOnCompleteListener(this) { task: Task<Boolean?> ->
                if (task.isSuccessful) {
                    Constants.mBaseUrl = mFirebaseRemoteConfig.getString("sportsApiUrl")
                    Constants.mApiKey = mFirebaseRemoteConfig.getString("sportsApiKey")

                    Constants.HOME_BANNER_AD_ID = mFirebaseRemoteConfig.getString(Constants.bannerAdsId)
                    Constants.INTERSTITIAL_AD_ID = mFirebaseRemoteConfig.getString(Constants.interstitialAdsId)
                    Constants.HOME_NATIVE_AD_ID = mFirebaseRemoteConfig.getString(Constants.nativeAdsId)
                    Constants.HOME_NATIVE_BANNER_AD_ID = mFirebaseRemoteConfig.getString(Constants.nativeBannerAdsId)

                    putKey(
                        this,
                        Constants.ABOUT_US_URL,
                        mFirebaseRemoteConfig.getString("about_us_url")
                    )
                    putKey(
                        this,
                        Constants.PRIVACY_POLICY,
                        mFirebaseRemoteConfig.getString("privacy_policy")
                    )
                    putKey(
                        this,
                        Constants.TERMS_CONDITION,
                        mFirebaseRemoteConfig.getString("terms_condition")
                    )

                    putKey(
                        this,
                        Constants.isShowInterstitialAdsOnPin,
                        mFirebaseRemoteConfig.getBoolean("isShowInterstitialAdsOnPin")
                    )
                    putKey(
                        this,
                        Constants.isShowInterstitialAds,
                        mFirebaseRemoteConfig.getBoolean("isShowInterstitialAds")
                    )
                    putKey(
                        this,
                        Constants.isShowBannerAds,
                        mFirebaseRemoteConfig.getBoolean("isShowBannerAds")
                    )
                    putKey(
                        this,
                        Constants.adsNetworkType,
                        mFirebaseRemoteConfig.getString("adsNetworkType")
                    )
                    putKey(
                        this,
                        Constants.isShowNativeBannerAds,
                        mFirebaseRemoteConfig.getBoolean("isShowNativeBannerAds")
                    )
                    putKey(
                        this,
                        Constants.isShowInterstitialAdsToMatchDetails,
                        mFirebaseRemoteConfig.getBoolean("isShowInterstitialAdsToMatchDetails")
                    )
                    putKey(
                        this,
                        Constants.isShowInterstitialAdsToSeriesDetail,
                        mFirebaseRemoteConfig.getBoolean("isShowInterstitialAdsToSeriesDetail")
                    )
                    putKey(
                        this,
                        Constants.isShowNativeAds,
                        mFirebaseRemoteConfig.getBoolean("isShowNativeAds")
                    )

                    Handler().postDelayed({
                        val mainIntent = Intent(this, MainActivity::class.java)
                        this.startActivity(mainIntent)
                        this.finishAffinity()
                    }, 500)
                } else {
                    Toasty.error(this, "Server Error").show()
                }
            }
    }

    /*
    @Override
    public void initView() {
      //  binding.appText.setAnimation(AnimationUtils.loadAnimation(this, R.anim.fade_in));

     */
    /*   if (SharedHelper.getNightMode(this) == 0) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_AUTO_TIME);
        } else if (SharedHelper.getNightMode(this) == 1) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        } else if (SharedHelper.getNightMode(this) == 2) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        }*/
    /*

        new Handler().postDelayed(() -> {
            final Intent mainIntent = new Intent(this, MainActivity.class);
            this.startActivity(mainIntent);
        //    this.finishAffinity();
        }, 1500);
    }*/
}
