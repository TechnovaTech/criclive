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

package com.nextzen.cricketbuzz.ui.fragments.home_news;

import com.nextzen.cricketbuzz.base.MvpView;
import com.nextzen.cricketbuzz.data.models.news.NewsDetailsModel;
import com.nextzen.cricketbuzz.data.models.shortsNews.ShortNewsModel;

import java.util.List;

public interface NewsFragmentIView extends MvpView {

    void onSuccess(List<ShortNewsModel> newsModelList);
    void onSuccessDetails(NewsDetailsModel newsDetailsModel);
    void onError(Throwable e);
}
