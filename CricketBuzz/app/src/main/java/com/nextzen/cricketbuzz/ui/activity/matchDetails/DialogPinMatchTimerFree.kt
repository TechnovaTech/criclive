/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 9/9/24, 11:37 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 9/9/24, 11:37 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.activity.matchDetails

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.nextzen.cricketbuzz.base.BaseBottomSheetDialogFragment
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.databinding.DialogPinMatchVideoAdsBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.widget.FloatingScoreWidgetService
import com.facebook.ads.Ad
import com.facebook.ads.AdError
import com.facebook.ads.InterstitialAd
import com.facebook.ads.InterstitialAdListener
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import es.dmoral.toasty.Toasty

class DialogPinMatchTimerFree: BaseBottomSheetDialogFragment<DialogPinMatchVideoAdsBinding>() {

    fun newInstance(matchId: String?, status: String?, innings: String?): DialogPinMatchTimerFree {
        val fragment = DialogPinMatchTimerFree()
        val args = Bundle()
        args.putString("matchID", matchId)
        args.putString("status", status)
        args.putString("innings", innings)
        fragment.arguments = args
        return fragment
    }
    private var interstitialAd: InterstitialAd? = null

    var matchID: String? = null
    var status: String = ""
    var innings: String = "0"
    var isAdsLoaded: Boolean = false

    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): DialogPinMatchVideoAdsBinding {
       return DialogPinMatchVideoAdsBinding.inflate(getLayoutInflater())
    }
    private var f30123v: CountDownTimer? = null

    override fun initView(view: View?) {
        val bundle = arguments
        if (bundle != null) {
            matchID = bundle.getString("matchID")
            status = bundle.getString("status")!!
            innings = bundle.getString("innings")!!
        }

        CountDownForPinAds(5000L, 1000L).start()
        binding.dialogCountdownCloseButton.setOnClickListener {
            dismiss()
        }
    }

    fun showAd() {

        if (SharedHelper.getKey(requireContext(), Constants.adsNetworkType, "Facebook") == "AdMob"){
            val adRequest = AdRequest.Builder().build()

            com.google.android.gms.ads.interstitial.InterstitialAd.load(requireContext(),Constants.INTERSTITIAL_AD_ID,
                adRequest, object : InterstitialAdLoadCallback() {
                    override fun onAdFailedToLoad(adError: LoadAdError) {
                        Log.d("TAG", adError.toString())
                        isAdsLoaded = false
                        Toasty.error(requireContext(), "Failed to load ads").show()
                    }

                    override fun onAdLoaded(interstitialAd: com.google.android.gms.ads.interstitial.InterstitialAd) {
                        Log.d("TAG", "Ad was loaded.")
                        isAdsLoaded = true

                        interstitialAd.show(requireActivity())

                        interstitialAd.fullScreenContentCallback = object: FullScreenContentCallback() {
                            override fun onAdClicked() {
                                // Called when a click is recorded for an ad.
                                Log.d("TAG", "Ad was clicked.")
                            }

                            override fun onAdDismissedFullScreenContent() {
                                // Called when ad is dismissed.
                                Log.d("TAG", "Ad dismissed fullscreen content.")
                                startFloatingWidgetService()
                            }

                            override fun onAdFailedToShowFullScreenContent(p0: com.google.android.gms.ads.AdError) {
                                // Called when ad fails to show.
                                Log.e("TAG", "Ad failed to show fullscreen content.")
                            }

                            override fun onAdImpression() {
                                // Called when an impression is recorded for an ad.
                                Log.d("TAG", "Ad recorded an impression.")
                            }

                            override fun onAdShowedFullScreenContent() {
                                // Called when ad is shown.
                                Log.d("TAG", "Ad showed fullscreen content.")
                            }
                        }
                    }
                })
        } else {
            interstitialAd = InterstitialAd(requireContext(), Constants.INTERSTITIAL_AD_ID)

            interstitialAd?.loadAd(
                interstitialAd?.buildLoadAdConfig()
                    ?.withAdListener(object : InterstitialAdListener {
                        override fun onInterstitialDisplayed(ad: Ad?) {
                            // Called when the interstitial ad is displayed
                            Log.d("InterstitialAdNEW", "Interstitial ad displayed.")
                        }

                        override fun onInterstitialDismissed(ad: Ad?) {
                            // Called when the interstitial ad is dismissed
                            Log.d("InterstitialAdNEW", "Interstitial ad dismissed.")
                            startFloatingWidgetService()
                        }

                        override fun onError(ad: Ad?, adError: AdError) {
                            // Handle the error
                            Log.e("InterstitialAdNEW", "Ad failed to load: ${adError.errorMessage}")
                            isAdsLoaded = false
                            Toasty.error(requireContext(), "Failed to load ads").show()
                        }

                        override fun onAdLoaded(ad: Ad?) {
                            // Called when the ad has been successfully loaded
                            Log.d("InterstitialAdNEW", "Ad loaded successfully.")
                            // Show the ad when it's loaded

                            isAdsLoaded = true
                            if (interstitialAd?.isAdLoaded == true) {
                                interstitialAd?.show()
                            }
                        }

                        override fun onAdClicked(ad: Ad?) {
                            // Called when the ad is clicked
                            Log.d("InterstitialAdNEW", "Ad clicked.")
                        }

                        override fun onLoggingImpression(ad: Ad?) {
                            // Called when an impression is logged
                            Log.d("InterstitialAdNEW", "Ad impression logged.")
                        }
                    })
                    ?.build()!!
            )
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        interstitialAd?.destroy()
    }

    inner class CountDownForPinAds internal constructor(millisInFuture: Long, countDownInterval: Long) :
        CountDownTimer(millisInFuture, countDownInterval) {
        override fun onFinish() {
            showAd()
           /* if (isAdsLoaded){
                showAd()
            } else {
                dismiss()
            }*/
        }

        // android.os.CountDownTimer
        @SuppressLint("SetTextI18n")
        override fun onTick(millisUntilFinished: Long) {
            binding.dialogCountDownTextViewAd.text = "Watch Ad to unlock in " + ((millisUntilFinished / 1000) + 1) + "s"
        }
    }
    private fun startFloatingWidgetService() {
        dismiss()
        val intent = Intent(requireContext(), FloatingScoreWidgetService::class.java)
        intent.putExtra("matchID", matchID)
        intent.putExtra("status", status)
        intent.putExtra("innings", innings)
        requireContext().startService(intent)
        requireActivity().moveTaskToBack(true)

    }

}