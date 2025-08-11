/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */
package com.nextzen.cricketbuzz.data.local

import android.content.Context
import android.content.SharedPreferences


object SharedHelper {
    private var sharedPreferences: SharedPreferences? = null
    private var editor: SharedPreferences.Editor? = null
    var apiState: String = ""

    fun putTotalDistance(context: Context, key: String?, value: Float) {
        sharedPreferences = getSharedPreferences(context)
        editor = sharedPreferences!!.edit()
        editor!!.putFloat(key, value)
        editor!!.apply()
    }

    @Throws(NullPointerException::class)
    fun getSharedPreferences(mContext: Context): SharedPreferences {
        return mContext.getSharedPreferences(
            mContext.applicationContext.packageName,
            Context.MODE_PRIVATE
        )
    }

    fun getTotalDistance(context: Context, Key: String?): Float {
        sharedPreferences = getSharedPreferences(context)
        return sharedPreferences!!.getFloat(Key, 0f)
    }


    @JvmStatic
    fun putKey(context: Context, key: String?, value: String?) {
        sharedPreferences = getSharedPreferences(context)
        editor = sharedPreferences!!.edit()
        editor!!.putString(key, value)
        editor!!.apply()
    }

    fun getKey(context: Context, key: String?): String? {
        sharedPreferences = getSharedPreferences(context)
        return sharedPreferences!!.getString(key, "")
    }

    // Dark = 1, Light = 0
    @JvmStatic
    fun getNightMode(context: Context): Int {
        sharedPreferences = getSharedPreferences(context)
        return sharedPreferences!!.getInt("nightMode", 1)
    }

    fun setNightMode(context: Context, value: Int) {
        sharedPreferences = getSharedPreferences(context)
        editor = sharedPreferences!!.edit()
        editor!!.putInt("nightMode", value)
        editor!!.apply()
    }

    @JvmStatic
    fun putKey(context: Context, key: String?, value: Boolean?) {
        sharedPreferences = getSharedPreferences(context)
        editor = sharedPreferences!!.edit()
        editor!!.putBoolean(key, value!!)
        editor!!.apply()
    }

    fun putKey(context: Context, key: String?, value: Int?) {
        sharedPreferences = getSharedPreferences(context)
        editor = sharedPreferences!!.edit()
        editor!!.putInt(key, value!!)
        editor!!.apply()
    }

    fun getIntKey(context: Context, key: String?): Int {
        sharedPreferences = getSharedPreferences(context)
        return sharedPreferences!!.getInt(key, -1)
    }

    fun getBoolKey(context: Context, key: String?): Boolean {
        sharedPreferences = getSharedPreferences(context)
        return sharedPreferences!!.getBoolean(key, false)
    }

    fun getKey(context: Context, key: String?, defaultValue: String?): String? {
        sharedPreferences = getSharedPreferences(context)
        return sharedPreferences!!.getString(key, defaultValue)
    }

    fun clearSharedPreferences(context: Context) {
        sharedPreferences = getSharedPreferences(context)
        sharedPreferences!!.edit().clear().apply()
    }

    @JvmStatic
    fun putKeyFCM(context: Context, key: String?, value: String?) {
        sharedPreferences = getSharedPreferences(context)
        editor = sharedPreferences!!.edit()
        editor!!.putString(key, value)
        editor!!.apply()
    }

    fun getKeyFCM(context: Context, key: String?): String? {
        sharedPreferences = getSharedPreferences(context)
        return sharedPreferences!!.getString(key, "")
    }
}