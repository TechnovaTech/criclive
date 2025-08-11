/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/22/24, 12:17 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/22/24, 12:17 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.fragments.series

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.models.seriesModel.SeriesModel
import com.nextzen.cricketbuzz.databinding.FragmentSeriesListBinding
import com.nextzen.cricketbuzz.ui.activity.seriesActivity.SeriesActivityIView
import com.nextzen.cricketbuzz.ui.activity.seriesActivity.SeriesActivityPresenter
import com.nextzen.cricketbuzz.ui.global.adapter.SeriesAdapter

class FragmentSeries: BaseFragment<FragmentSeriesListBinding>(), SeriesActivityIView {

    var adapter: SeriesAdapter? = null
    var filter: String? = null

    var presenter: SeriesActivityPresenter<FragmentSeries> = SeriesActivityPresenter()

    fun newInstance(filter: String): FragmentSeries {
        val fragment = FragmentSeries()
        val args = Bundle()
        args.putString("KEY_ARG", filter)
        fragment.arguments = args
        return fragment
    }

    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentSeriesListBinding {
       return FragmentSeriesListBinding.inflate(inflater!!, container, false)
    }

    override fun initView(view: View?) {
        presenter.attachView(this)

        if (arguments != null) {
            filter = requireArguments().getString("KEY_ARG")
        }

        binding.moveToTopBtn.visibility = View.GONE
        binding.loading.visibility = View.VISIBLE

        adapter = SeriesAdapter(ArrayList(), requireContext())
        val mLayoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        binding.recyclerView.layoutManager = mLayoutManager
        binding.recyclerView.itemAnimator = DefaultItemAnimator()
        binding.recyclerView.adapter = adapter
        binding.recyclerView.setHasFixedSize(true)
        binding.recyclerView.isSaveEnabled = false
        binding.recyclerView.isNestedScrollingEnabled = true
        presenter.getSeries(filter)

        val layoutManager = binding.recyclerView.layoutManager as LinearLayoutManager
        binding.recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener(){
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                val firstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition()
                if (firstVisibleItemPosition > 5) {
                    binding.moveToTopBtn.visibility = View.VISIBLE
                } else {
                    binding.moveToTopBtn.visibility = View.GONE
                }
            }
        })

        binding.moveToTopBtn.setOnClickListener {
            binding.recyclerView.smoothScrollToPosition(0)
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onSuccess(list: List<SeriesModel?>?) {
        binding.loading.visibility = View.GONE

        if (list.isNullOrEmpty()) {
            binding.noData.noDataFound.visibility = View.VISIBLE
            binding.recyclerView.visibility = View.GONE
        } else {
            binding.noData.noDataFound.visibility = View.GONE
            adapter!!.setList(list.filterNotNull())
            adapter!!.notifyDataSetChanged()

            if (list.indexOfFirst { it!!.seriesStatus == "live" } != -1){
                binding.recyclerView.scrollToPosition(list.indexOfFirst { it!!.seriesStatus == "live" })
            } else if (list.indexOfFirst { it!!.seriesStatus == "upcoming" } != -1){
                binding.recyclerView.scrollToPosition(list.indexOfFirst { it!!.seriesStatus == "upcoming" })
            } else {
                binding.recyclerView.scrollToPosition(list.size - 1)
            }

            binding.recyclerView.visibility = View.VISIBLE
        }
    }

}