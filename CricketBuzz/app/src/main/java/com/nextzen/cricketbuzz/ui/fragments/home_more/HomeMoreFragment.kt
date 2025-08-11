/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/7/24, 12:30 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/7/24, 12:30 PM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.home_more

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CompoundButton
import android.widget.Toast
import com.nextzen.cricketbuzz.BuildConfig
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.local.SharedHelper.getBoolKey
import com.nextzen.cricketbuzz.data.local.SharedHelper.getKey
import com.nextzen.cricketbuzz.data.local.SharedHelper.getNightMode
import com.nextzen.cricketbuzz.data.local.SharedHelper.putKey
import com.nextzen.cricketbuzz.databinding.FragmentMoreBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.RankingActivity.ActivityMensRanking
import com.nextzen.cricketbuzz.ui.activity.RankingActivity.ActivityWomenRanking
import com.nextzen.cricketbuzz.ui.activity.seriesActivity.SeriesActivity
import com.google.firebase.messaging.FirebaseMessaging

class HomeMoreFragment : BaseFragment<FragmentMoreBinding?>() {
    override fun getViewBinding(
        inflater: LayoutInflater?,
        container: ViewGroup?
    ): FragmentMoreBinding {
        return FragmentMoreBinding.inflate(inflater!!, container, false)
    }

    @SuppressLint("SetTextI18n")
    override fun initView(view: View) {
        binding!!.appVersionName.text = "Version: " + BuildConfig.VERSION_NAME
        binding!!.layoutAppTheme.setOnClickListener {
            val bottomSheet = DialogAppThemeSettings()
            bottomSheet.show(parentFragmentManager, "ModalBottomSheet")
        }
        binding!!.layoutAllSeries.setOnClickListener {
            startActivity(
                Intent(
                    context, SeriesActivity::class.java
                )
            )
        }
        binding!!.layoutMenRaking.setOnClickListener {
            startActivity(
                Intent(
                    context, ActivityMensRanking::class.java
                )
            )
        }
        binding!!.layoutWomenRaking.setOnClickListener {
            startActivity(
                Intent(
                    context, ActivityWomenRanking::class.java
                )
            )
        }
        binding!!.layoutAboutUs.setOnClickListener {
            val urlIntent = Intent(Intent.ACTION_VIEW, Uri.parse(getKey(requireContext(), Constants.ABOUT_US_URL)))
            startActivity(urlIntent)
        }
        binding!!.layoutPrivacy.setOnClickListener {
            val urlIntent = Intent(Intent.ACTION_VIEW, Uri.parse(getKey(requireContext(), Constants.PRIVACY_POLICY)))
            startActivity(urlIntent)
        }
        binding!!.layoutTermsCondition.setOnClickListener {
            val urlIntent = Intent(Intent.ACTION_VIEW, Uri.parse(getKey(requireContext(), Constants.TERMS_CONDITION)))
            startActivity(urlIntent)
        }
        binding!!.notificationSwitch.setChecked(getBoolKey(requireContext(), "isGetNotification"))
        binding!!.notificationSwitch.setOnCheckedChangeListener { _: CompoundButton?, isChecked: Boolean ->
            putKey(requireContext(), "isGetNotification", isChecked)
            if (isChecked) {
                FirebaseMessaging.getInstance()
                    .subscribeToTopic(Constants.NOTIFICATION_SUBSCRIBE_TOPIC_ALL)
                    .addOnCompleteListener {
                        Toast.makeText(
                            requireContext(),
                            "Subscribed to CrickTime Notification",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
            } else {
                FirebaseMessaging.getInstance()
                    .unsubscribeFromTopic(Constants.NOTIFICATION_SUBSCRIBE_TOPIC_ALL)
                    .addOnCompleteListener {
                        Toast.makeText(
                            requireContext(),
                            "Unsubscribed from CrickTime Notification",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
            }
        }
        binding!!.layoutRate.setOnClickListener {
            rateApp()
        }
        binding!!.layoutShareApp.setOnClickListener {
            shareApp()
        }

        // binding.darkSwitch
    }

    fun setupToolBar(str: String?, str2: String?) {
        if (getNightMode(requireContext()) == 1) {
            return
        }
        val gradientDrawable = GradientDrawable(
            GradientDrawable.Orientation.BR_TL, intArrayOf(
                Color.parseColor(str), Color.parseColor(str2)
            )
        )
        gradientDrawable.cornerRadius = 0.0f
        binding!!.topHeader.background = gradientDrawable
    }
}
