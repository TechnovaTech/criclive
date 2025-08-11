/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 9/10/24, 12:12 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 9/10/24, 12:12 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.custom;

import android.graphics.Rect;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {
    private int spacingPx;
    private int spacingPy;
    private boolean add;

    public GridSpacingItemDecoration(int i10, int i11, boolean z10) {
        this.spacingPx = i10;
        this.spacingPy = i11;
        this.add = z10;
    }

    @Override
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
        super.getItemOffsets(rect, view, parent, state);
        int d02 = parent.getChildLayoutPosition(view);
        int i10 = this.spacingPx;
        int i11 = d02 % i10;
        if (this.add) {
            int i12 = this.spacingPy;
            rect.left = i12 - ((i11 * i12) / i10);
            rect.right = ((i11 + 1) * i12) / i10;
            if (d02 < i10) {
                rect.top = i12;
            }
            rect.bottom = i12;
            return;
        }
        int i13 = this.spacingPy;
        rect.left = (i11 * i13) / i10;
        rect.right = i13 - (((i11 + 1) * i13) / i10);
        if (d02 >= i10) {
            rect.top = i13;
        }
    }

}
