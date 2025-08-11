/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 9/11/24, 12:04 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 9/11/24, 12:04 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.custom

import android.content.Context
import android.util.AttributeSet
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.databinding.BannerAdsViewLayoutBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.facebook.ads.Ad
import com.facebook.ads.AdError
import com.facebook.ads.AdListener
import com.facebook.ads.AdSize
import com.facebook.ads.AdView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.LoadAdError

class BannerAdsViewLayout @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr){

    private val binding: BannerAdsViewLayoutBinding = BannerAdsViewLayoutBinding.inflate(
        LayoutInflater.from(context), this, true)

    private var adMobView: com.google.android.gms.ads.AdView? = null
    private var adView: AdView? = null
    private var placementId: String? = null
    private var adListener: AdListener? = null

    init {

    }

    fun setPlacementId(placementId: String) {
        this.placementId = placementId

        if (SharedHelper.getBoolKey(context, Constants.isShowBannerAds)){
            binding.rootLayout.visibility = View.VISIBLE
            if (SharedHelper.getKey(context, Constants.adsNetworkType, "Facebook") == "AdMob") {
                setupAdMobBannerAd()
            } else {
                setupFanBannerAd()
            }
        } else {
            binding.rootLayout.visibility = View.GONE
        }
    }

    private fun setupFanBannerAd() {
        if (placementId == null) {
            return
        }

        adView = AdView(context, placementId!!, AdSize.BANNER_HEIGHT_50)
        binding.mAdViewLayout.addView(adView)
        adView?.loadAd()

        adListener = object : AdListener {
            override fun onAdLoaded(ad: Ad?) {
                binding.bannerAdContainer.visibility = VISIBLE
                Log.d("AdsError", "onAdLoaded")
            }

            override fun onError(ad: Ad?, adError: AdError?) {
                binding.bannerAdContainer.visibility = GONE
                Log.d("AdsError", adError!!.errorMessage)
            }

            override fun onAdClicked(ad: Ad?) {
            }

            override fun onLoggingImpression(ad: Ad?) {
            }
        }

        adView?.loadAd(adView?.buildLoadAdConfig()?.withAdListener(adListener!!)!!.build())
    }

    private fun setupAdMobBannerAd() {
        if (placementId == null) {
            return
        }
        adMobView = com.google.android.gms.ads.AdView(context)
        adMobView?.setAdSize(com.google.android.gms.ads.AdSize.BANNER)
        adMobView?.adUnitId = placementId.toString()
        // adView?.adUnitId = placementId
        binding.adContainer.addView(adMobView)

        val adRequest = AdRequest.Builder().build()
        adMobView?.loadAd(adRequest)

        adMobView?.adListener = object : com.google.android.gms.ads.AdListener() {
            override fun onAdLoaded() {
                // Called when an ad is loaded successfully
                binding.bannerAdContainer.visibility = VISIBLE
                Log.d("CustomAdView", "Ad loaded successfully.")
            }

            override fun onAdFailedToLoad(p0: LoadAdError) {
                // Called when an ad request failed
                binding.bannerAdContainer.visibility = GONE
                Log.e("CustomAdView", "Ad failed to load with error code: ${p0.code}")
            }

            override fun onAdOpened() {
                // Called when an ad opens an overlay
                Log.d("CustomAdView", "Ad opened.")
            }

            override fun onAdClosed() {
                // Called when the user returns to the app after tapping on the ad
                Log.d("CustomAdView", "Ad closed.")
            }
        }
    }


    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        adView?.destroy()
    }

    public fun destroy(){
        onDetachedFromWindow();
    }

}