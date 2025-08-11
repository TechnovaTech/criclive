/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/19/24, 11:45 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/19/24, 11:45 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.fragments.home_news;

import com.nextzen.cricketbuzz.base.MvpPresenter;

public interface NewsFragmentIPresenter<V extends NewsFragmentIView> extends MvpPresenter<V> {
    void getShortNews(int page, int limit);
    void getNewsDetails(String id);
}


