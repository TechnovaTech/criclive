/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 10/7/24, 1:47 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 10/7/24, 1:47 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.activity

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.view.View
import android.webkit.WebView
import com.nextzen.cricketbuzz.base.BaseActivity
import com.nextzen.cricketbuzz.databinding.ActivityWebviewBinding

class ActivityWebView: BaseActivity<ActivityWebviewBinding>() {

    var url: String? = null

    override fun getViewBinding(): ActivityWebviewBinding {
        return ActivityWebviewBinding.inflate(layoutInflater);
    }

    @SuppressLint("SetJavaScriptEnabled")
    override fun initView() {




        binding.newsClose.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
            finish()
        }

        binding.activityWebviewProgress.visibility = View.VISIBLE
        binding.activityWebviewProgress.isIndeterminate = true
        binding.activityWebviewWebview.visibility = View.GONE

        binding.activityWebviewWebview.settings.javaScriptEnabled = true
        binding.activityWebviewWebview.settings.domStorageEnabled = true

        binding.activityWebviewWebview.webViewClient = WebViewClient()

        binding.activityWebviewWebview.setBackgroundColor(0)

        if (intent.hasExtra("url")) {
            url = intent.getStringExtra("url")
            binding.activityWebviewWebview.loadUrl(url!!)
        }
    }

     inner class WebViewClient : android.webkit.WebViewClient() {

         override fun onPageFinished(view: WebView?, url: String?) {
             binding.activityWebviewProgress.visibility = View.GONE
             binding.activityWebviewWebview.visibility = View.VISIBLE
             super.onPageFinished(view, url)
         }
         override fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean {
             if (url!!.startsWith("tel:")){
                 startActivity(Intent(Intent.ACTION_DIAL, Uri.parse(url)))
                 return true
             }
             if (url.startsWith("mailto:")){
                 startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                 return true
             }
             view?.loadUrl(url)
             return true
         }
         override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
             super.onPageStarted(view, url, favicon)
         }


     }

    @Override
    override fun onBackPressed() {
        if (binding.activityWebviewWebview.canGoBack()){
            binding.activityWebviewWebview.goBack()
        } else {
            super.onBackPressed()
        }

    }
}