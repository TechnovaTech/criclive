/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 10/8/24, 12:59 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 10/8/24, 12:59 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.custom

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.databinding.AdmobNativeAdsViewLayoutBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.google.android.gms.ads.AdLoader
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.nativead.MediaView
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdOptions

class AdMobNativeAdsView  @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayout(context, attrs, defStyleAttr) {

    private val binding = AdmobNativeAdsViewLayoutBinding.inflate(LayoutInflater.from(context), this, true)
    private var nativeAd: NativeAd? = null

    fun loadNativeAd(adUnitId: String) {
        if (SharedHelper.getBoolKey(context, Constants.isShowNativeAds)){
            binding.unifiedNativeAdviewDv4.visibility = VISIBLE
            val adLoader = AdLoader.Builder(context, adUnitId)
                .forNativeAd { nativeAd ->
                    this.nativeAd?.destroy()
                    this.nativeAd = nativeAd
                    populateNativeAdView(nativeAd)
                }
                .withNativeAdOptions(NativeAdOptions.Builder().build())
                .build()

            adLoader.loadAd(AdRequest.Builder().build())
        } else {
            binding.unifiedNativeAdviewDv4.visibility = GONE
        }
    }

    private fun populateNativeAdView(nativeAd: NativeAd) {
        // Set headline
        binding.nativeAdDv4Headline.text = nativeAd.headline
        binding.unifiedNativeAdviewDv4.headlineView = binding.nativeAdDv4Headline

        // Set body
        nativeAd.body?.let {
            binding.nativeAdDv4Body.text = it
            binding.unifiedNativeAdviewDv4.bodyView = binding.nativeAdDv4Body
        }

        // Set icon if available
        nativeAd.icon?.let {
            binding.nativeAdDv4CardImage.setImageDrawable(it.drawable)
            binding.unifiedNativeAdviewDv4.iconView = binding.nativeAdDv4CardImage
        }

        // Call to action
        nativeAd.callToAction?.let {
            binding.nativeAdDv4CallToAction.text = it
            binding.unifiedNativeAdviewDv4.callToActionView = binding.nativeAdDv4CallToAction
        }

        // Bind the MediaView
        val mediaView: MediaView = binding.nativeAdDv4CardMedia
        binding.unifiedNativeAdviewDv4.mediaView = mediaView
        mediaView.mediaContent = nativeAd.mediaContent


        // Set advertiser
        nativeAd.advertiser?.let {
            binding.nativeAdDv4AdvertiserStore.text = it
            binding.unifiedNativeAdviewDv4.advertiserView = binding.nativeAdDv4AdvertiserStore
        }

        // Register the views with NativeAdView
        binding.unifiedNativeAdviewDv4.setNativeAd(nativeAd)
    }

    override fun onDetachedFromWindow() {
        nativeAd?.destroy()
        super.onDetachedFromWindow()
    }
}