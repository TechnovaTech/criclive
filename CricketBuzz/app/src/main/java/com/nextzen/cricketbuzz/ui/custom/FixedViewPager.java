/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/7/24, 4:36 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/7/24, 4:36 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

public class FixedViewPager extends ViewPager {

    boolean mIsScrollable = true;

    public FixedViewPager(Context context) {
        super(context);
    }

    public FixedViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public void setScrollable(boolean isScrollable) {
        this.mIsScrollable = isScrollable;
    }

    @Override public boolean onInterceptTouchEvent(MotionEvent arg0) {
        if (mIsScrollable)
            return super.onInterceptTouchEvent(arg0);
        else return false;
    }

    @Override
    public boolean onTouchEvent(MotionEvent ev) {
        if (mIsScrollable) {
            return super.onTouchEvent(ev);
        } else {
            return false;
        }

    }

}
