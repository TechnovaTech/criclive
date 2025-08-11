/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/9/24, 12:38 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/9/24, 12:38 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.fragments.home_series

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.models.seriesModel.SeriesModel
import com.nextzen.cricketbuzz.databinding.FragmentSeriesListBinding
import com.nextzen.cricketbuzz.ui.global.adapter.SeriesAdapter

class InternationalSeriesListFragment : BaseFragment<FragmentSeriesListBinding?>(),
    SeriesFragmentIView {
    var presenter: SeriesFragmentPresenter<InternationalSeriesListFragment> =
        SeriesFragmentPresenter()


    var adapter: SeriesAdapter? = null
    override fun getViewBinding(
        inflater: LayoutInflater?,
        container: ViewGroup?
    ): FragmentSeriesListBinding {
        return FragmentSeriesListBinding.inflate(inflater!!, container, false)
    }

    override fun initView(view: View) {
        presenter.attachView(this)

        binding!!.loading.visibility = View.VISIBLE

        adapter = SeriesAdapter(ArrayList(), requireContext())
        val mLayoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        binding!!.recyclerView.layoutManager = mLayoutManager
        binding!!.recyclerView.itemAnimator = DefaultItemAnimator()
        binding!!.recyclerView.adapter = adapter
        binding!!.recyclerView.setHasFixedSize(true)
        binding!!.recyclerView.isSaveEnabled = false
        binding!!.recyclerView.isNestedScrollingEnabled = true


        presenter.getSeriesListOngoing("international")
    }

    override fun onSuccessFinished(list: List<SeriesModel>) {
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onSuccessOngoing(list: List<SeriesModel>) {
        binding!!.loading.visibility = View.GONE

        if (list.isEmpty()) {
            binding!!.noData.noDataFound.visibility = View.VISIBLE
            binding!!.recyclerView.visibility = View.GONE
        } else {
            binding!!.noData.noDataFound.visibility = View.GONE
            binding!!.recyclerView.visibility = View.VISIBLE
            adapter!!.setList(list)
            adapter!!.notifyDataSetChanged()
        }
    }

    override fun onSuccessUpcoming(list: List<SeriesModel>) {
    }
}

