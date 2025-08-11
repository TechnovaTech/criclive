/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/20/24, 3:14 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/20/24, 3:14 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.global.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.data.models.shortsNews.ShortNewsModel
import com.nextzen.cricketbuzz.databinding.ItemNewsBigImageCardBinding
import com.nextzen.cricketbuzz.databinding.ItemNewsListCardBinding
import com.nextzen.cricketbuzz.ui.activity.ActivityWebView

class NewsAdapter(list: MutableList<ShortNewsModel>, context: Context) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    private val VIEW_HEAD = 1
    private val VIEW_ITEM = 2
    private val VIEW_AD = 3

    var newsList: MutableList<ShortNewsModel>
    var thisContext: Context

    init {
        this.newsList = list
        this.thisContext = context
    }

    fun setList(list: MutableList<ShortNewsModel>?) {
        if (list != null) {
            this.newsList = list
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        if (viewType == VIEW_HEAD) {
            val itemView : ItemNewsBigImageCardBinding = ItemNewsBigImageCardBinding.inflate(inflater, parent, false)
            return MyViewHolderBig(itemView)
        } else {
            val itemView = ItemNewsListCardBinding.inflate(inflater, parent, false)
            return MyViewHolder(itemView)
        }
    }

    @SuppressLint("SetTextI18n", "NotifyDataSetChanged", "UseCompatLoadingForDrawables")
    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        return if (holder.itemViewType == VIEW_ITEM){
            showListCard((holder as MyViewHolder), position)
        } else {
            showBigListCard((holder as MyViewHolderBig), position)
        }
    }

    override fun getItemCount(): Int {
        return newsList.size
    }

    override fun getItemViewType(position: Int): Int {
        return  VIEW_HEAD
        /*val news: NewsModel = newsList[position]

        return if (position == 0 || position > 1 && (position + 1) % 3 == 1) {
            VIEW_HEAD
        } else {
            VIEW_ITEM
        }*/
    }

    inner class MyViewHolder(binding: ItemNewsListCardBinding) : RecyclerView.ViewHolder(binding.root) {
        var binding: ItemNewsListCardBinding = binding

    }
    private fun showListCard(holder: RecyclerView.ViewHolder, position: Int){
        val binding = (holder as MyViewHolder).binding
        val response: ShortNewsModel = newsList[position]

        holder.binding.newsTitle.text = response.title
        holder.binding.newsDescription.text = response.summary

    /*    val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        inputFormat.timeZone = TimeZone.getTimeZone("UTC")
        val outputFormat = SimpleDateFormat("dd MMMM, yyyy 'at' hh:mm a", Locale.getDefault())
        val date = inputFormat.parse(response.publishAt)*/

        holder.binding.newsDate.text = response.publishAt

      /*  if (date != null){

        }
*/

        if (!response.image.isNullOrEmpty()){

            Glide.with(thisContext)
                .load(response.image)
                .apply(
                    RequestOptions
                        .placeholderOf(R.drawable.placeholder)
                        .dontAnimate()
                        .error(R.drawable.placeholder))
                .into(holder.binding.newsImage)
        } else {

            Glide.with(thisContext)
                .load(response.media?.filterNotNull()?.first()?.uRL)
                .apply(
                    RequestOptions
                        .placeholderOf(R.drawable.placeholder)
                        .dontAnimate()
                        .error(R.drawable.placeholder))
                .into(holder.binding.newsImage)
        }


        binding.newsDate.text = response.source?.name.toString()
    /*    holder.binding.itemCard.setOnClickListener {
            val intent = Intent(thisContext, NewsDetailsActivity::class.java)
            intent.putExtra("postId", response.id.toString())
            intent.putExtra("label", response.title)
            intent.putExtra("image", response.image)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            thisContext.startActivity(intent)
        }*/

        holder.binding.itemCard.setOnClickListener {
            val intent = Intent(thisContext, ActivityWebView::class.java)
            intent.putExtra("url", response.url.toString())
            intent.putExtra("label", response.title)
            intent.putExtra("image", response.image)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            thisContext.startActivity(intent)
        }
    }

    inner class MyViewHolderBig(binding: ItemNewsBigImageCardBinding) : RecyclerView.ViewHolder(binding.root) {
        var binding: ItemNewsBigImageCardBinding = binding

    }

    @SuppressLint("SetTextI18n")
    private fun showBigListCard(holder: RecyclerView.ViewHolder, position: Int){
        val binding = (holder as MyViewHolderBig).binding
        val response: ShortNewsModel = newsList[position]

        holder.binding.newsTitle.text = response.title
        holder.binding.newsDescription.text = response.summary

     /*   val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        inputFormat.timeZone = TimeZone.getTimeZone("UTC")
        val outputFormat = SimpleDateFormat("dd MMMM, yyyy 'at' hh:mm a", Locale.getDefault())
        val date = inputFormat.parse(response.publishAt)
        if (date != null){
            holder.binding.newsDate.text = response.publishAt
        }*/

        holder.binding.newsDate.text = response.publishAt


        if (!response.image.isNullOrEmpty()){

            Glide.with(thisContext)
                .load(response.image)
                .apply(
                    RequestOptions
                        .placeholderOf(R.drawable.placeholder)
                        .dontAnimate()
                        .error(R.drawable.placeholder))
                .into(holder.binding.newsImage)
        } else {

            Glide.with(thisContext)
                .load(response.media?.filterNotNull()?.first()?.uRL)
                .apply(
                    RequestOptions
                        .placeholderOf(R.drawable.placeholder)
                        .dontAnimate()
                        .error(R.drawable.placeholder))
                .into(holder.binding.newsImage)
        }

        binding.newsDate.text = response.source?.name.toString()

        holder.binding.itemCard.setOnClickListener {
            val intent = Intent(thisContext, ActivityWebView::class.java)
            intent.putExtra("url", response.url.toString())
            intent.putExtra("label", response.title)
            intent.putExtra("image", response.image)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            thisContext.startActivity(intent)
        }
     /*   holder.binding.itemCard.setOnClickListener {
            val intent = Intent(thisContext, NewsDetailsActivity::class.java)
            intent.putExtra("postId", response.id.toString())
            intent.putExtra("label", response.title)
            intent.putExtra("image", response.image)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            thisContext.startActivity(intent)
        }*/

    }
}