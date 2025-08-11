/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/20/24, 12:19 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/20/24, 12:19 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.activity.newsActivity

import android.annotation.SuppressLint
import android.graphics.PorterDuff
import android.graphics.drawable.Drawable
import android.os.Build
import android.transition.Explode
import android.view.MenuItem
import androidx.annotation.RequiresApi
import androidx.core.text.parseAsHtml
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseActivity
import com.nextzen.cricketbuzz.data.models.news.NewsDetailsModel
import com.nextzen.cricketbuzz.data.models.shortsNews.ShortNewsModel
import com.nextzen.cricketbuzz.databinding.ActivityNewsDetailsBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.fragments.home_news.NewsFragmentIView
import com.nextzen.cricketbuzz.ui.fragments.home_news.NewsFragmentPresenter
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone
import java.util.concurrent.TimeUnit


class NewsDetailsActivity: BaseActivity<ActivityNewsDetailsBinding>(), NewsFragmentIView {

    private var postId: String? = null

    private var presenter: NewsFragmentPresenter<NewsDetailsActivity> = NewsFragmentPresenter()

    override fun getViewBinding(): ActivityNewsDetailsBinding {
        setDarkLightStatsBarItem()
       return ActivityNewsDetailsBinding.inflate(layoutInflater)
    }

    @RequiresApi(Build.VERSION_CODES.M)
    @SuppressLint("UseCompatLoadingForDrawables")
    override fun initView() {
        presenter.attachView(this)
        window.exitTransition = Explode()
        val intent = intent
        val bundle = intent.extras
        if (bundle != null) {
            postId = bundle.getString("postId")
        }

        binding.collapsingToobar.setExpandedTitleColor(resources.getColor(android.R.color.transparent))
        binding.collapsingToobar.setCollapsedTitleTextColor(resources.getColor(R.color.primary_text))
        setSupportActionBar(binding.newsToolbar)
        val supportActionBar = supportActionBar
        var upArrow: Drawable = getResources().getDrawable(R.drawable.ic_back);
        upArrow.setColorFilter(getColor(R.color.primary_text), PorterDuff.Mode.SRC_ATOP);
        supportActionBar!!.setHomeAsUpIndicator(upArrow)
        supportActionBar.setDisplayHomeAsUpEnabled(true)
        presenter.getNewsDetails(postId)
        binding.bannerAds.setPlacementId(Constants.HOME_BANNER_AD_ID)

    }

    override fun onSuccess(newsModelList: MutableList<ShortNewsModel>?) {

    }


    override fun onSuccessDetails(newsDetailsModel: NewsDetailsModel?) {

        if (newsDetailsModel != null){
            Glide.with(this)
                .load(newsDetailsModel.image)
                .apply(RequestOptions()
                        .placeholder(R.drawable.placeholder)
                        .error(R.drawable.placeholder)
                        .dontAnimate())
                .into(binding.newsImage)

            binding.collapsingToobar.title = newsDetailsModel.title
            binding.heading.text = newsDetailsModel.title
            binding.date.text = getTimeAgo(newsDetailsModel.publishedAt)
            binding.content.text = newsDetailsModel.content.parseAsHtml()

        }

    }

    fun getTimeAgo(dateString: String): String? {
        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        inputFormat.timeZone = TimeZone.getTimeZone("UTC")

        val pastDate = inputFormat.parse(dateString) ?: return null
        val currentTime = System.currentTimeMillis()
        val timeDifference = currentTime - pastDate.time

        val seconds = TimeUnit.MILLISECONDS.toSeconds(timeDifference)
        val minutes = TimeUnit.MILLISECONDS.toMinutes(timeDifference)
        val hours = TimeUnit.MILLISECONDS.toHours(timeDifference)
        val days = TimeUnit.MILLISECONDS.toDays(timeDifference)

        return when {
            seconds < 60 -> "$seconds seconds ago"
            minutes < 60 -> "$minutes minutes ago"
            hours < 24 -> "$hours hours ago"
            days < 7 -> "$days days ago"
            days < 30 -> "${days / 7} weeks ago"
            days < 365 -> "${days / 30} months ago"
            else -> "${days / 365} years ago"
        }
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            android.R.id.home -> onBackPressed()
        }
        return super.onOptionsItemSelected(item)
    }
}