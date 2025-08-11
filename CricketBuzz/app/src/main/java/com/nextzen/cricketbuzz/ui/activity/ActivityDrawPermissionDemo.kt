/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 10/4/24, 8:56 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 10/4/24, 8:56 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.activity

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.annotation.RequiresApi
import com.nextzen.cricketbuzz.base.BaseActivity
import com.nextzen.cricketbuzz.databinding.ActivityPopupDrawDisplayPermissionBinding

class ActivityDrawPermissionDemo: BaseActivity<ActivityPopupDrawDisplayPermissionBinding>() {

    override fun getViewBinding(): ActivityPopupDrawDisplayPermissionBinding {
        return ActivityPopupDrawDisplayPermissionBinding.inflate(layoutInflater)
    }

    @RequiresApi(Build.VERSION_CODES.M)
    override fun initView() {

        binding!!.continueTextview.setOnClickListener {
            if (!Settings.canDrawOverlays(this)) {
                askPermission()
            }
        }

        binding!!.notNow.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
            finish();
        }

    }


    @RequiresApi(api = Build.VERSION_CODES.M)
    private fun askPermission() {
        val intent = Intent(
            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
            Uri.parse("package:$packageName")
        )
        startActivityForResult(intent, 2084)
    }

    @RequiresApi(Build.VERSION_CODES.M)
    override fun onResume() {
        super.onResume()
        if (Settings.canDrawOverlays(this)) {
            onBackPressedDispatcher.onBackPressed()
            finish()
        }
    }

}