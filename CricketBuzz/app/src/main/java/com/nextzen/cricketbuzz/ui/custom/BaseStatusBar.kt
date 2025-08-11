/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/9/24, 6:10 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/9/24, 6:10 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.ui.custom

import android.content.Context
import android.content.res.Resources
import android.util.AttributeSet
import android.view.View
import android.view.WindowInsets

class BaseStatusBar(context: Context?, attrs: AttributeSet?) : View(context, attrs) {
    private var height = 0

    init {
        systemUiVisibility = 1024
    }

    private fun a(dp: Float): Int {
        return Math.round(dp * Resources.getSystem().displayMetrics.density)
    }

    override fun onApplyWindowInsets(insets: WindowInsets): WindowInsets {
        this.height = a(40.0f)
        return insets.consumeSystemWindowInsets()
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        setMeasuredDimension(MeasureSpec.getSize(widthMeasureSpec), this.height)
    }
}
