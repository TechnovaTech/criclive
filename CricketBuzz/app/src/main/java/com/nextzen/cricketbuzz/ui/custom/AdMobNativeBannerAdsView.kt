/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 10/8/24, 12:32 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 10/8/24, 12:32 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.custom

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import android.widget.LinearLayout
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.databinding.AdmobNativeBannerAdsViewLayoutBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.google.android.gms.ads.AdLoader
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdListener
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.formats.NativeAdOptions
import com.google.android.gms.ads.nativead.NativeAd

class AdMobNativeBannerAdsView  @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayout(context, attrs, defStyleAttr) {

    private var nativeAd: NativeAd? = null
    private val binding: AdmobNativeBannerAdsViewLayoutBinding = AdmobNativeBannerAdsViewLayoutBinding.inflate(
        LayoutInflater.from(context), this, true)

    fun loadNativeAd(adUnitId: String) {
        if (SharedHelper.getBoolKey(context, Constants.isShowNativeBannerAds)){
            binding.nativeBannerAdView.visibility = View.VISIBLE
            // AdLoader to load native banner ads
            val adLoader = AdLoader.Builder(context, adUnitId)
                .forNativeAd { nativeAd ->
                    // Destroy the previous native ad if it's no longer needed
                    this.nativeAd?.destroy()

                    // Assign the new native ad
                    this.nativeAd = nativeAd

                    // Populate the native ad view with the native ad assets
                    populateNativeAdView(nativeAd)
                }
                .withAdListener(object : AdListener() {
                    override fun onAdFailedToLoad(p0: LoadAdError) {
                        // Handle ad loading failure
                    }
                })
                .withNativeAdOptions(
                    NativeAdOptions.Builder()
                        .setAdChoicesPlacement(NativeAdOptions.ADCHOICES_TOP_RIGHT)
                        .build()
                )
                .build()

            // Start loading the ad
            adLoader.loadAd(AdRequest.Builder().build())
        }else{
            binding.nativeBannerAdView.visibility = View.GONE
        }

    }

    private fun populateNativeAdView(nativeAd: NativeAd) {
        // Set the headline
        binding.adHeadline.text = nativeAd.headline
        binding.nativeBannerAdView.headlineView = binding.adHeadline

        // Set the call to action
        binding.adCallToAction.text = nativeAd.callToAction
        binding.nativeBannerAdView.callToActionView = binding.adCallToAction

        // Set the app icon
        val icon = nativeAd.icon
        if (icon != null) {
            binding.adAppIcon.setImageDrawable(icon.drawable)
            binding.nativeBannerAdView.iconView = binding.adAppIcon
            binding.adAppIcon.visibility = VISIBLE
        } else {
            binding.adAppIcon.visibility = GONE
        }

        // Set social context (if available)
        binding.adSocialContext.text = nativeAd.advertiser
        binding.nativeBannerAdView.setNativeAd(nativeAd)
    }

    override fun onDetachedFromWindow() {
        // Destroy the native ad to avoid memory leaks
        nativeAd?.destroy()
        super.onDetachedFromWindow()
    }
}