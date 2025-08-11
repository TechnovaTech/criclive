/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/19/24, 11:46 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/19/24, 11:46 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.fragments.home_main;

import com.nextzen.cricketbuzz.base.MvpView;
import com.nextzen.cricketbuzz.data.models.featuredModel.FeaturedModel;
import com.nextzen.cricketbuzz.data.models.news.NewsModel;
import com.nextzen.cricketbuzz.data.models.shortsNews.ShortNewsModel;

import java.util.List;

public interface HomeFragmentIView extends MvpView {

    void onSuccess(List<FeaturedModel> featuredModelList);
    void onSuccessNews(List<NewsModel> newsModels);
    void onSuccessShortNews(List<ShortNewsModel> newsModels);
    void onError(Throwable e);
}
