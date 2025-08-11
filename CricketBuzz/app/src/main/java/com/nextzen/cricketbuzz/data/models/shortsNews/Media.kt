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

data class Media(
    @SerializedName("Height")
    val height: Int?,
    @SerializedName("URL")
    val uRL: String?,
    @SerializedName("Width")
    val width: Int?
)