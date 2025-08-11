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

data class Source(
    @SerializedName("CountryID")
    val countryID: Int?,
    @SerializedName("Description")
    val description: String?,
    @SerializedName("ID")
    val iD: Int?,
    @SerializedName("ImgVer")
    val imgVer: Int?,
    @SerializedName("Lang")
    val lang: Int?,
    @SerializedName("LogoUrl")
    val logoUrl: String?,
    @SerializedName("Name")
    val name: String?,
    @SerializedName("URL")
    val uRL: String?
)