/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.base;


import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;

import com.nextzen.cricketbuzz.BuildConfig;
import com.nextzen.cricketbuzz.MvpApplication;
import com.nextzen.cricketbuzz.R;
import com.google.gson.Gson;

import java.util.Objects;

public abstract class BaseFragment<VB extends ViewBinding> extends Fragment implements MvpView {

    public static int liveCount = 0;

    protected View view;

    public VB binding;
    private MvpApplication mvpApplication;
    public abstract VB getViewBinding(LayoutInflater inflater, ViewGroup container);
    public abstract void initView(View view);

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = getViewBinding(inflater, container);

        initView(binding.getRoot());

        return binding.getRoot();
    }

    @Override
    public FragmentActivity activity() {
        return getActivity();
    }

    public static String convertDate(String dateInMilliseconds,String dateFormat) {
        return DateFormat.format(dateFormat, Long.parseLong(dateInMilliseconds)).toString();
    }

    public void onErrorBase(Throwable e) throws Exception {
        ((BaseActivity<?>) requireActivity()).onErrorBase(e);
    }


    public String printJSON(Object o) {
        return new Gson().toJson(o);
    }
    @Override
    public void onError(Throwable throwable) {

        try {
            if (throwable != null){
                if (getActivity() != null){
                    ((BaseActivity<?>) getActivity()).onError(throwable);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public static int convertDpToPx(Context context, float dp) {
        return (int) (dp * context.getResources().getDisplayMetrics().density);
    }

    public MvpApplication getApplication() {
        if (mvpApplication == null) {
            mvpApplication = (MvpApplication) requireActivity().getApplication();
        }
        return mvpApplication;
    }
    @SuppressLint("StringFormatInvalid")
    public void shareApp() {
        try {
            String appName = getString(R.string.app_name);
            Intent i = new Intent(Intent.ACTION_SEND);
            i.setType("text/plain");
            i.putExtra(Intent.EXTRA_SUBJECT, appName);
            i.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_content) + BuildConfig.APPLICATION_ID);
            startActivity(Intent.createChooser(i, "Choose One"));
        } catch (Exception e) {
            Log.e("Error", Objects.requireNonNull(e.getMessage()));
        }
    }

    public void rateApp() {
        Uri uri = Uri.parse("market://details?id=" + BuildConfig.APPLICATION_ID);
        Intent myAppLinkToMarket = new Intent(Intent.ACTION_VIEW, uri);
        try {
            startActivity(myAppLinkToMarket);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(getActivity(), "Something goes wrong!", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onResume() {
        super.onResume();
    }
}
