/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 9/11/24, 2:38 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 9/11/24, 2:39 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.custom


import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.view.View
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.databinding.FacebookNativeAdsViewBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.facebook.ads.Ad
import com.facebook.ads.AdError
import com.facebook.ads.NativeAd
import com.facebook.ads.NativeAdLayout
import com.facebook.ads.NativeAdListener

class FacebookNativeAdView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : NativeAdLayout(context, attrs, defStyleAttr) {

    private val binding: FacebookNativeAdsViewBinding =
        FacebookNativeAdsViewBinding.inflate(LayoutInflater.from(context), this, true)

    private var nativeAd: NativeAd? = null

    init {
        // Initialize view here if needed
    }

    fun loadNativeAd(placementId: String) {

        if (SharedHelper.getBoolKey(context, Constants.isShowNativeAds)){
            binding.nativeAdContainer.visibility = VISIBLE
            // Initialize the native ad with the placement ID
            nativeAd = NativeAd(context, placementId)

            nativeAd?.loadAd(
                nativeAd?.buildLoadAdConfig()?.withAdListener(object : NativeAdListener {
                    override fun onAdLoaded(ad: Ad?) {
                        if (nativeAd != null && nativeAd == ad) {
                            // Inflate the ad into the view
                            populateAdView(nativeAd!!)
                        }
                    }

                    override fun onError(ad: Ad?, adError: AdError?) {
                        // Handle the error
                    }

                    override fun onAdClicked(ad: Ad?) {
                        // Handle the ad click
                    }

                    override fun onLoggingImpression(ad: Ad?) {
                        // Handle logging impression
                    }

                    override fun onMediaDownloaded(ad: Ad?) {
                        // Handle media download
                    }
                })?.build()!!
            )
        } else {
            binding.nativeAdContainer.visibility = GONE
        }
    }

    private fun populateAdView(nativeAd: NativeAd) {
        // Unregister any previous views
        nativeAd.unregisterView()

        // Set the ad title, body, and other elements
        binding.nativeAdTitle.text = nativeAd.advertiserName
        binding.nativeAdBody.text = nativeAd.adBodyText
        binding.nativeAdSocialContext.text = nativeAd.adSocialContext
        binding.nativeAdSponsoredLabel.text = nativeAd.sponsoredTranslation


        // Set the call-to-action button
        binding.nativeAdCallToAction.text = nativeAd.adCallToAction
        binding.nativeAdCallToAction.visibility = if (nativeAd.hasCallToAction()) VISIBLE else GONE

        // Register the ad view for interaction

        val clickableViews: MutableList<View> = ArrayList()
        clickableViews.add(binding.nativeAdTitle)
        clickableViews.add(binding.nativeAdCallToAction)
        clickableViews.add(binding.nativeAdIcon)

        nativeAd.registerViewForInteraction(
            this,
            binding.nativeAdMedia,
            binding.nativeAdIcon,
            clickableViews
        )
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        nativeAd?.destroy()
    }
}
