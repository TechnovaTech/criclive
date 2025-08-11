/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/9/24, 5:04 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/9/24, 5:04 PM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.series_details

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import com.nextzen.cricketbuzz.base.BaseFragment
import com.nextzen.cricketbuzz.data.models.seriesDetails.point_tables.PointTableModel
import com.nextzen.cricketbuzz.databinding.FragmentSeriesPointTableBinding
import com.nextzen.cricketbuzz.ui.global.adapter.SeriesPointTableAdapter

class SeriesPointTableFragment : BaseFragment<FragmentSeriesPointTableBinding?>() {

    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): FragmentSeriesPointTableBinding {
        return FragmentSeriesPointTableBinding.inflate(inflater!!, container, false)
    }
    var adapter: SeriesPointTableAdapter? = null

    override fun initView(view: View) {
        adapter = SeriesPointTableAdapter(ArrayList(), requireContext())

        binding!!.loading.visibility = View.VISIBLE
        binding!!.seriesPointTableRv.visibility = View.GONE
        val mLayoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        binding!!.seriesPointTableRv.layoutManager = mLayoutManager
        binding!!.seriesPointTableRv.itemAnimator = DefaultItemAnimator()
        binding!!.seriesPointTableRv.adapter = adapter
        binding!!.seriesPointTableRv.setHasFixedSize(true)
        binding!!.seriesPointTableRv.isSaveEnabled = false
        binding!!.seriesPointTableRv.isNestedScrollingEnabled = true
    }

    @SuppressLint("NotifyDataSetChanged")
    fun setPointTable(standings: List<PointTableModel?>) {
        binding!!.loading.visibility = View.GONE
        if (standings.isNotEmpty()) {
            adapter!!.setList(standings.filterNotNull())
            adapter!!.notifyDataSetChanged()
            binding!!.seriesPointTableRv.visibility = View.VISIBLE
        } else {
            binding!!.noData.noDataFound.visibility = View.VISIBLE
            binding!!.seriesPointTableRv.visibility = View.GONE
        }
    }
}
