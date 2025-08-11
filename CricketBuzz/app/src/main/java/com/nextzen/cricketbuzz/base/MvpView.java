/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */
package com.nextzen.cricketbuzz.base;

import android.app.Activity;

public interface MvpView {

    Activity activity();

    void onError(Throwable throwable);
}
