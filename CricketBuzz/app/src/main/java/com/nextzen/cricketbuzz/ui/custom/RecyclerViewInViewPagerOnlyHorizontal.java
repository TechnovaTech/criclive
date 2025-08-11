/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/11/24, 2:26 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/11/24, 2:26 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.custom;


import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class RecyclerViewInViewPagerOnlyHorizontal extends RecyclerView {

    static class RecyclerViewInViewPager implements OnItemTouchListener {
        RecyclerViewInViewPager() {
        }

        public boolean onInterceptTouchEvent(@NotNull @NonNull RecyclerView recyclerView, @NotNull @NonNull MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                recyclerView.getParent().requestDisallowInterceptTouchEvent(true);
            } else if (action == 1) {
                recyclerView.getParent().requestDisallowInterceptTouchEvent(false);
            }
            return false;
        }

        public void onRequestDisallowInterceptTouchEvent(boolean z3) {
        }

        public void onTouchEvent(@NotNull @NonNull RecyclerView recyclerView, @NotNull @NonNull MotionEvent motionEvent) {
        }
    }

    public RecyclerViewInViewPagerOnlyHorizontal(@NotNull @NonNull Context context) {
        super(context);
        Update();
    }

    private void Update() {
        addOnItemTouchListener(new RecyclerViewInViewPager());
    }

    public RecyclerViewInViewPagerOnlyHorizontal(@NotNull @NonNull Context context, @Nullable @androidx.annotation.Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Update();
    }

    public RecyclerViewInViewPagerOnlyHorizontal(@NotNull @NonNull Context context, @Nullable @androidx.annotation.Nullable AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        Update();
    }
}
