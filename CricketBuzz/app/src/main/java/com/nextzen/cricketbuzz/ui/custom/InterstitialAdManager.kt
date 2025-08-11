/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 10/4/24, 8:01 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 10/4/24, 8:01 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.custom

import android.app.Activity
import android.content.Context
import android.util.Log
import com.facebook.ads.Ad
import com.facebook.ads.AdError
import com.facebook.ads.InterstitialAd
import com.facebook.ads.InterstitialAdListener
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class InterstitialAdManager(private val context: Context, private val placementId: String) {

    private var interstitialAd: InterstitialAd? = null
    private var iadMobInterstitialAd: com.google.android.gms.ads.interstitial.InterstitialAd? = null
    private var isLoadingAd = false
    private var adLoadCallback: InterstitialAdLoadCallback? = null

    init {
        // Initialize the Interstitial Ad
        interstitialAd = InterstitialAd(context, placementId)
       // loadAd()
    }
/*
    // Function to load the interstitial ad
    fun loadAd() {
        if (SharedHelper.getKey(context, Constants.adsNetworkType, "Facebook") == "AdMob"){
            admobAds()
        }else{
            facebookAds()
        }
    }*/

    fun showAdMob(activity: Activity) {
        if (isLoadingAd || iadMobInterstitialAd != null) {
            return
        }

        isLoadingAd = true
        val adRequest = AdRequest.Builder().build()

        com.google.android.gms.ads.interstitial.InterstitialAd.load(
            context,
            placementId,
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(p0: com.google.android.gms.ads.interstitial.InterstitialAd) {
                    Log.d("InterstitialAdManager", "Ad loaded ${p0.adUnitId}")
                    iadMobInterstitialAd = p0
                    isLoadingAd = false
                    p0.show(activity)
                }

                override fun onAdFailedToLoad(adError: LoadAdError) {
                    Log.d("InterstitialAdManager", "Failed to load ad: ${adError.message}")
                    iadMobInterstitialAd = null
                    isLoadingAd = false
                }
            }
        )

    }

  /*  fun facebookAds(){
        interstitialAd?.loadAd(
            interstitialAd?.buildLoadAdConfig()
                ?.withAdListener(object : InterstitialAdListener {
                    override fun onInterstitialDisplayed(ad: Ad?) {
                        // Called when the interstitial ad is displayed
                        Log.d("InterstitialAd", "Interstitial ad displayed.")
                    }

                    override fun onInterstitialDismissed(ad: Ad?) {
                        // Called when the interstitial ad is dismissed
                        Log.d("InterstitialAd", "Interstitial ad dismissed.")
                    }

                    override fun onError(ad: Ad?, adError: AdError) {
                        // Handle the error
                        Log.e("InterstitialAd", "Ad failed to load: ${adError.errorMessage}")
                    }

                    override fun onAdLoaded(ad: Ad?) {
                        // Called when the ad has been successfully loaded
                        Log.d("InterstitialAd", "Ad loaded successfully.")
                        // Show the ad when it's loaded
                        showAdFacebook()
                    }

                    override fun onAdClicked(ad: Ad?) {
                        // Called when the ad is clicked
                        Log.d("InterstitialAd", "Ad clicked.")
                    }

                    override fun onLoggingImpression(ad: Ad?) {
                        // Called when an impression is logged
                        Log.d("InterstitialAd", "Ad impression logged.")
                    }
                })
                ?.build()!!
        )
    }
*/
    // Function to show the interstitial ad
    fun showAdFacebook() {

      interstitialAd?.loadAd(
          interstitialAd?.buildLoadAdConfig()
              ?.withAdListener(object : InterstitialAdListener {
                  override fun onInterstitialDisplayed(ad: Ad?) {
                      // Called when the interstitial ad is displayed
                      Log.d("InterstitialAd", "Interstitial ad displayed.")
                  }

                  override fun onInterstitialDismissed(ad: Ad?) {
                      // Called when the interstitial ad is dismissed
                      Log.d("InterstitialAd", "Interstitial ad dismissed.")
                  }

                  override fun onError(ad: Ad?, adError: AdError) {
                      // Handle the error
                      Log.e("InterstitialAd", "Ad failed to load: ${adError.errorMessage}")
                  }

                  override fun onAdLoaded(ad: Ad?) {
                      // Called when the ad has been successfully loaded
                      Log.d("InterstitialAd", "Ad loaded successfully.")
                      // Show the ad when it's loaded

                      if (interstitialAd?.isAdLoaded == true) {
                          interstitialAd?.show()
                      } else {
                          Log.e("InterstitialAd", "Interstitial ad not loaded yet.")
                      }
                  }

                  override fun onAdClicked(ad: Ad?) {
                      // Called when the ad is clicked
                      Log.d("InterstitialAd", "Ad clicked.")
                  }

                  override fun onLoggingImpression(ad: Ad?) {
                      // Called when an impression is logged
                      Log.d("InterstitialAd", "Ad impression logged.")
                  }
              })
              ?.build()!!
      )

    }

    // Call this method to release resources when done
    fun destroyAd() {
        interstitialAd?.destroy()
    }
}