/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/7/24, 5:19 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/7/24, 5:19 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.fragments.home_fixtures

import android.util.Log
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RecyclerViewLoadMoreScroll(layoutManager: LinearLayoutManager) :
    RecyclerView.OnScrollListener() {
    private var isLoaded: Boolean = false
    private var lastVisibleItem = 0
    private var totalItemCount = 0
    private val layoutManager: RecyclerView.LayoutManager = layoutManager
    private var onLoadMoreListener: OnLoadMoreListener? = null

    fun interface OnLoadMoreListener {
        fun onLoadMore()
    }

    fun setLoaded() {
        isLoaded = false

        Log.d("RecyclerViewLoadMore", isLoaded.toString())
    }

    fun setOnLoadMoreListener(listener: OnLoadMoreListener?) {
        this.onLoadMoreListener = listener
    }

    override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
        super.onScrolled(recyclerView, dx, dy)

        if (dy <= 0) return

        totalItemCount = layoutManager.itemCount

        if (layoutManager is LinearLayoutManager) {
            lastVisibleItem = layoutManager.findLastVisibleItemPosition()
        }

        if (!isLoaded && lastVisibleItem == totalItemCount - 1) {
            if (onLoadMoreListener != null) {
                onLoadMoreListener!!.onLoadMore()
            }
            isLoaded = true
        }
    }

    companion object {
        private const val VISIBLE_THRESHOLD = 5
    }
}
