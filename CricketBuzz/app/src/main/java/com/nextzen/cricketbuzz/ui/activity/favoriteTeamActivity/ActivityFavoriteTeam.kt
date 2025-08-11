/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 9/10/24, 11:20 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 9/10/24, 11:20 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.activity.favoriteTeamActivity

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.DrawableContainer
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.StateListDrawable
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.MvpApplication
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseActivity
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.data.models.favTeamModel.FavTeamModel
import com.nextzen.cricketbuzz.data.network.APIClient
import com.nextzen.cricketbuzz.databinding.ActivityFavoriteTeamBinding
import com.nextzen.cricketbuzz.databinding.ItemFavoriteTeamBinding
import com.nextzen.cricketbuzz.ui.activity.MainActivity
import com.nextzen.cricketbuzz.ui.custom.GridSpacingItemDecoration
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.schedulers.Schedulers


class ActivityFavoriteTeam: BaseActivity<ActivityFavoriteTeamBinding>() {

    private val disposables = CompositeDisposable()
    private var adapter: Adapter? = null
    private var mvpApplication: MvpApplication? = null
    var selected: Boolean = false
    override fun getViewBinding(): ActivityFavoriteTeamBinding {
        return ActivityFavoriteTeamBinding.inflate(layoutInflater)
    }

    override fun initView() {
        setStatusBarTransparent()
        adapter = Adapter(ArrayList(), this, this)
        val mLayoutManager: RecyclerView.LayoutManager = GridLayoutManager(this, 3)
        binding.recyclerView.setLayoutManager(mLayoutManager)
        binding.recyclerView.addItemDecoration(GridSpacingItemDecoration(3, getGirdMetrics(5), true))
        binding.recyclerView.setItemAnimator(DefaultItemAnimator())
        binding.recyclerView.setAdapter(adapter)
        setBackgroundColorDefault()
        getData()

        binding.favoriteContinue.setOnClickListener{
            if (selected) {
                val intent = Intent(this, MainActivity::class.java)
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Please select any series to proceed", Toast.LENGTH_LONG).show()
            }
        }

    }

    private fun getGirdMetrics(int: Int): Int {
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, int.toFloat(), resources.displayMetrics))
    }
    private fun getData() {
        APIClient.getAPIClient().favTeams
            ?.subscribeOn(Schedulers.io())
            ?.observeOn(AndroidSchedulers.mainThread())?.let {
                disposables.add(
                it
                    .subscribe({ showData(it) },
                        { e: Throwable? -> this.onError(e) })
            )
            }
    }
    private fun getMvpApplication(): MvpApplication {
        if (this.mvpApplication == null) {
            this.mvpApplication = application as MvpApplication
        }
        return this.mvpApplication!!
    }
    @SuppressLint("NotifyDataSetChanged")
    private fun showData(lists: List<FavTeamModel?>?){

        binding.recyclerViewShimmer.visibility = View.GONE
        binding.recyclerView.visibility = View.VISIBLE
        if (lists != null) {
            adapter?.setList(lists.sortedBy { it!!.teamName })
        }
        adapter?.notifyDataSetChanged()

    }
    private fun setBackgroundColorDefault() {
        if (SharedHelper.getNightMode(this) == 1) {
            return
        }
        val gradientDrawable = GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            intArrayOf(Color.parseColor("#828282"), Color.parseColor("#828282"))
        )
        gradientDrawable.cornerRadius = 0.0f
        binding.layoutFavoriteTheme.background = gradientDrawable
        binding.favoriteContinue.setBackgroundColor(Color.parseColor("#828282"))

    }

    fun setColor(aVar: FavTeamModel) {
        val f10: Float
        try {
            binding.favoriteContinue.setBackgroundColor(Color.parseColor(aVar.downColor))
            getMvpApplication().setUpColor(aVar.upColor)
            getMvpApplication().setDownColor(aVar.downColor)
            if (SharedHelper.getNightMode(this) == 1) {
                return
            }
            val gradientDrawable = GradientDrawable(
                GradientDrawable.Orientation.TL_BR, intArrayOf(
                    Color.parseColor(aVar.themeColorCode), Color.parseColor(aVar.themeColorCode)
                )
            )
            gradientDrawable.cornerRadius = 0.0f
            binding.layoutFavoriteTheme.background = gradientDrawable
        } catch (unused: IllegalArgumentException) {
            binding.favoriteContinue.setBackgroundColor(Color.parseColor("#828282"))
            if (SharedHelper.getNightMode(this) == 1) {
                return
            }
            Toast.makeText(this, "No color code found", Toast.LENGTH_LONG).show()
            val gradientDrawable2 = GradientDrawable(
                GradientDrawable.Orientation.TL_BR, intArrayOf(
                    Color.parseColor("#828282"), Color.parseColor("#828282")
                )
            )
            gradientDrawable2.cornerRadius = 0.0f
            binding.layoutFavoriteTheme.background = gradientDrawable2
        }
    }
    class Adapter(list: List<FavTeamModel>, context: Context, activity: ActivityFavoriteTeam) : RecyclerView.Adapter<Adapter.MyViewHolder>() {
        private var lists: List<FavTeamModel> = list
        var thisContext: Context = context
        var activity: ActivityFavoriteTeam = activity
        private var selectedItem = -1

        @SuppressLint("NotifyDataSetChanged")
        fun setList(list: List<FavTeamModel?>) {
            this.lists = list as List<FavTeamModel>
            notifyDataSetChanged()
        }

        inner class ViewOnClickListenerC0341a internal constructor(
            private val viewHolder: RecyclerView.ViewHolder,
            private val favTeamModel: FavTeamModel,
            val position: Int
        ) :
            View.OnClickListener {

            override fun onClick(view: View) {
                (viewHolder as MyViewHolder).binding.layoutFavorite.isSelected = true
                activity.selected = true
                activity.setColor(this.favTeamModel)
                if (selectedItem != position) {
                    notifyItemChanged(selectedItem)
                    selectedItem = position
                }
            }
        }
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {

            val inflater = LayoutInflater.from(parent.context)
            val binding: ItemFavoriteTeamBinding = ItemFavoriteTeamBinding.inflate(inflater, parent, false)

            return MyViewHolder(binding)
        }

        @SuppressLint("SetTextI18n")
        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {

            holder.binding.favoriteTeamName.text = lists[position].teamName
            val children = ((holder.binding.layoutFavorite.background as StateListDrawable).constantState as DrawableContainer.DrawableContainerState?)!!.children
            val gradientDrawable = children[0] as GradientDrawable

            gradientDrawable.setStroke(5, Color.parseColor(lists[position].upColor))

            if (selectedItem == -1) {
                holder.binding.layoutFavorite.isSelected = false
            } else if (selectedItem == position) {
                holder.binding.layoutFavorite.isSelected = true
            } else {
                holder.binding.layoutFavorite.isSelected = false
            }
            holder.binding.layoutFavorite.setOnClickListener(ViewOnClickListenerC0341a(holder, lists[position], position))

            Glide.with(thisContext)
                .load("https://onecricketnews.akamaized.net/Teams/"+ lists[position].fKey + ".png?impolicy=oc_mobile")
                .apply(
                    RequestOptions()
                        .placeholder(R.drawable.placeholder)
                        .error(R.drawable.placeholder)
                        .dontAnimate()
                )
                .into(holder.binding.favoriteTeamLogo)

        }

        override fun getItemCount(): Int {
            return lists.size
        }

        class MyViewHolder internal constructor(binding: ItemFavoriteTeamBinding) : RecyclerView.ViewHolder(binding.root) {
            val binding: ItemFavoriteTeamBinding = binding
        }
    }

}