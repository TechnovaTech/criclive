/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 10/7/24, 1:28 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 10/7/24, 1:28 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.data.models.shortsNews


import com.google.gson.annotations.SerializedName

data class ShortNewsModel(
    @SerializedName("id")
    val id: Int?,
    @SerializedName("image")
    val image: String?,
    @SerializedName("media")
    val media: List<Media?>?,
    @SerializedName("publishAt")
    val publishAt: String?,
    @SerializedName("source")
    val source: Source?,
    @SerializedName("sourceId")
    val sourceId: Int?,
    @SerializedName("summary")
    val summary: String?,
    @SerializedName("title")
    val title: String?,
    @SerializedName("url")
    val url: String?
)