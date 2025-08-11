/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/19/24, 11:45 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/19/24, 11:45 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.fragments.home_news

import android.annotation.SuppressLint
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.data.models.news.NewsDetailsModel
import com.nextzen.cricketbuzz.data.models.shortsNews.ShortNewsModel
import com.nextzen.cricketbuzz.databinding.FragmentHomeNewsBinding
import com.nextzen.cricketbuzz.ui.global.adapter.NewsAdapter

class HomeNewsFragment: BaseFragment<FragmentHomeNewsBinding>(), NewsFragmentIView {

    private var newsAdapter: NewsAdapter? = null
    private val presenter: NewsFragmentPresenter<HomeNewsFragment> = NewsFragmentPresenter()
    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentHomeNewsBinding {
        return FragmentHomeNewsBinding.inflate(inflater!!, container, false)
    }
    override fun initView(view: View?) {
        presenter.attachView(this)

        newsAdapter = NewsAdapter(mutableListOf(), requireActivity())
        val mLayoutManager: RecyclerView.LayoutManager = GridLayoutManager(requireActivity(), 2)
        binding.newRv.setLayoutManager(mLayoutManager)
        binding.newRv.setItemAnimator(DefaultItemAnimator())
        binding.newRv.setAdapter(newsAdapter)
        binding.newRv.setHasFixedSize(true)

        binding.loading.visibility = View.VISIBLE

        presenter.getShortNews(0,40);

    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onSuccess(newsModelList: MutableList<ShortNewsModel>?) {

        binding.loading.visibility = View.GONE

        if (newsModelList.isNullOrEmpty()) {
            newsAdapter!!.newsList.clear()
            newsAdapter!!.notifyDataSetChanged()
            binding.newRv.visibility = View.GONE
        } else {
            newsAdapter!!.newsList.clear()
            newsAdapter!!.setList(newsModelList)
            newsAdapter!!.notifyDataSetChanged()
            binding.newRv.visibility = View.VISIBLE
        }
    }

    override fun onSuccessDetails(newsDetailsModel: NewsDetailsModel?) {

    }

    private fun setSelectedBaseColor() {
        val upColor: String = application.upColor()
        val downColor: String = application.downColor()

        if (SharedHelper.getNightMode(requireContext()) == 1) {
            return
        }
        val gradientDrawable = GradientDrawable(GradientDrawable.Orientation.BR_TL, intArrayOf(Color.parseColor(upColor), Color.parseColor(downColor)))
        gradientDrawable.cornerRadius = 0.0f
        binding.topHeader.background = gradientDrawable
    }

}