/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 9/4/24, 12:37 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 9/4/24, 12:37 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

public class SpringRelativeLayout extends RelativeLayout {
    public int f38547o;
    public int f38548p;
    public long f38549q;
    public float f38550r;
    public float f38551s;

    public boolean f38552t;
    public boolean f38553u;

    public SpringRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        setWillNotDraw(false);
    }

    public SpringRelativeLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f38549q = 0L;
        this.f38552t = false;
        this.f38553u = true;
    }
}