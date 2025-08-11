/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 9/11/24, 1:49 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 9/11/24, 1:49 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.custom

import android.content.Context
import android.util.AttributeSet
import android.util.Log
import android.view.LayoutInflater
import android.widget.FrameLayout
import androidx.core.view.isVisible
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.databinding.FacebookNativeBannerAdViewBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.facebook.ads.*

class FacebookNativeBannerAdView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private val binding: FacebookNativeBannerAdViewBinding =
        FacebookNativeBannerAdViewBinding.inflate(LayoutInflater.from(context), this, true)

    private var nativeBannerAd: NativeBannerAd? = null

    fun loadNativeBannerAd(placementId: String) {
        if (SharedHelper.getBoolKey(context, Constants.isShowNativeBannerAds)){
            binding.nativeAdLayout.visibility = VISIBLE
            // Initialize and load Facebook Native Banner Ad with the provided placement ID
            nativeBannerAd = NativeBannerAd(context, placementId)
            nativeBannerAd?.loadAd(
                nativeBannerAd?.buildLoadAdConfig()?.withAdListener(object : NativeAdListener {
                    override fun onAdLoaded(ad: Ad?) {

                        Log.d("AdsError NativeB", "onAdLoaded")
                        if (nativeBannerAd != null && nativeBannerAd == ad) {
                            // Inflate the native banner ad into the view
                            inflateAd(nativeBannerAd!!)
                        }
                    }

                    override fun onError(ad: Ad?, adError: AdError?) {
                        Log.d("AdsError NativeB", adError!!.errorMessage)
                        // Handle error
                    }

                    override fun onAdClicked(ad: Ad?) {
                        // Handle ad click
                    }

                    override fun onLoggingImpression(ad: Ad?) {
                        // Handle impression logging
                    }

                    override fun onMediaDownloaded(ad: Ad?) {
                        // Handle media downloaded
                    }
                })?.build()!!
            )
        } else {
            binding.nativeAdLayout.visibility = GONE
        }
    }
    private fun inflateAd(nativeBannerAd: NativeBannerAd) {
        // Unregister previous views
        nativeBannerAd.unregisterView()

        binding.nativeAdTitle.text = nativeBannerAd.advertiserName
        binding.nativeAdBody.text = nativeBannerAd.adBodyText
        binding.nativeAdCallToAction.text = nativeBannerAd.adCallToAction
        binding.nativeAdCallToAction.isVisible = nativeBannerAd.hasCallToAction()
        binding.nativeAdSponsoredLabel.text = nativeBannerAd.sponsoredTranslation
        // Set the AdIcon
        val adChoicesContainer = binding.adChoicesContainer
        val adOptionsView = AdOptionsView(context, nativeBannerAd, binding.nativeAdLayout)
        adChoicesContainer.removeAllViews()
        adChoicesContainer.addView(adOptionsView, 0)

        // Set the Native Ad View
        val clickableViews = listOf(binding.nativeAdCallToAction)
        nativeBannerAd.registerViewForInteraction(binding.root, binding.nativeIconView, clickableViews)
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        nativeBannerAd?.destroy()
    }

}
