/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.base;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.content.ContextCompat;
import androidx.viewbinding.ViewBinding;

import com.nextzen.cricketbuzz.R;
import com.nextzen.cricketbuzz.data.local.SharedHelper;
import com.nextzen.cricketbuzz.shared.Constants;
import com.nextzen.cricketbuzz.shared.LocaleHelper;
import com.nextzen.cricketbuzz.utils.SecurityUtils;
import com.google.firebase.remoteconfig.ConfigUpdate;
import com.google.firebase.remoteconfig.ConfigUpdateListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.google.gson.Gson;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

import es.dmoral.toasty.Toasty;
import okhttp3.ResponseBody;
import retrofit2.HttpException;

public abstract class BaseActivity<VB extends ViewBinding> extends AppCompatActivity implements MvpView {

    public VB binding;
    public Toast mToast;
    BasePresenter<BaseActivity<VB>> presenter = new BasePresenter<>();
    public abstract VB getViewBinding();

    public abstract void initView();

/*    public BaseActivity(ViewBinding viewBinding){
        this.binding = viewBinding;
    }*/
    @SuppressLint("InlinedApi")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {

        if (SharedHelper.getNightMode(this) == 0) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        } else if (SharedHelper.getNightMode(this) == 1) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        }

        super.onCreate(savedInstanceState);
        binding = getViewBinding();
        setContentView(binding.getRoot());

        FirebaseRemoteConfig mFirebaseRemoteConfig =  FirebaseRemoteConfig.getInstance();
        FirebaseRemoteConfigSettings configSettings = new FirebaseRemoteConfigSettings.Builder()
                .setMinimumFetchIntervalInSeconds(3600)
                .build();
        mFirebaseRemoteConfig.setConfigSettingsAsync(configSettings);
        mFirebaseRemoteConfig.setDefaultsAsync(R.xml.remote_config_defaults);
        mFirebaseRemoteConfig.fetchAndActivate()
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        Constants.mBaseUrl = mFirebaseRemoteConfig.getString("sportsApiUrl");
                        Constants.mApiKey = mFirebaseRemoteConfig.getString("sportsApiKey");

                        Constants.HOME_BANNER_AD_ID = mFirebaseRemoteConfig.getString(Constants.bannerAdsId);
                        Constants.INTERSTITIAL_AD_ID = mFirebaseRemoteConfig.getString(Constants.interstitialAdsId);
                        Constants.HOME_NATIVE_AD_ID = mFirebaseRemoteConfig.getString(Constants.nativeAdsId);
                        Constants.HOME_NATIVE_BANNER_AD_ID = mFirebaseRemoteConfig.getString(Constants.nativeBannerAdsId);

                        SharedHelper.putKey(
                                this,
                                Constants.ABOUT_US_URL,
                                mFirebaseRemoteConfig.getString("about_us_url")
                        );
                        SharedHelper.putKey(
                                this,
                                Constants.PRIVACY_POLICY,
                                mFirebaseRemoteConfig.getString("privacy_policy")
                        );
                        SharedHelper.putKey(
                                this,
                                Constants.TERMS_CONDITION,
                                mFirebaseRemoteConfig.getString("terms_condition")
                        );


                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.isShowInterstitialAdsOnPin,
                                mFirebaseRemoteConfig.getBoolean("isShowInterstitialAdsOnPin")
                        );

                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.isShowInterstitialAds,
                                mFirebaseRemoteConfig.getBoolean("isShowInterstitialAds")
                        );
                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.isShowBannerAds,
                                mFirebaseRemoteConfig.getBoolean("isShowBannerAds")
                        );
                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.adsNetworkType,
                                mFirebaseRemoteConfig.getString("adsNetworkType")
                        );
                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.isShowNativeBannerAds,
                                mFirebaseRemoteConfig.getBoolean("isShowNativeBannerAds")
                        );
                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.isShowInterstitialAdsToMatchDetails,
                                mFirebaseRemoteConfig.getBoolean("isShowInterstitialAdsToMatchDetails")
                        );
                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.isShowInterstitialAdsToSeriesDetail,
                                mFirebaseRemoteConfig.getBoolean("isShowInterstitialAdsToSeriesDetail")
                        );
                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.isShowNativeAds,
                                mFirebaseRemoteConfig.getBoolean("isShowNativeAds")
                        );
                    } else {
                        Toasty.error(BaseActivity.this, "Server Error").show();
                    }
                });

        mFirebaseRemoteConfig.addOnConfigUpdateListener(new ConfigUpdateListener() {
            @Override
            public void onUpdate(@NonNull ConfigUpdate configUpdate) {
                mFirebaseRemoteConfig.activate().addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Constants.mBaseUrl = mFirebaseRemoteConfig.getString("sportsApiUrl");
                        Constants.mApiKey = mFirebaseRemoteConfig.getString("sportsApiKey");

                        Constants.HOME_BANNER_AD_ID = mFirebaseRemoteConfig.getString(Constants.bannerAdsId);
                        Constants.INTERSTITIAL_AD_ID = mFirebaseRemoteConfig.getString(Constants.interstitialAdsId);
                        Constants.HOME_NATIVE_AD_ID = mFirebaseRemoteConfig.getString(Constants.nativeAdsId);
                        Constants.HOME_NATIVE_BANNER_AD_ID = mFirebaseRemoteConfig.getString(Constants.nativeBannerAdsId);

                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.isShowInterstitialAdsOnPin,
                                mFirebaseRemoteConfig.getBoolean("isShowInterstitialAdsOnPin")
                        );

                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.isShowInterstitialAds,
                                mFirebaseRemoteConfig.getBoolean("isShowInterstitialAds")
                        );
                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.isShowBannerAds,
                                mFirebaseRemoteConfig.getBoolean("isShowBannerAds")
                        );
                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.adsNetworkType,
                                mFirebaseRemoteConfig.getString("adsNetworkType")
                        );
                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.isShowNativeBannerAds,
                                mFirebaseRemoteConfig.getBoolean("isShowNativeBannerAds")
                        );
                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.isShowInterstitialAdsToMatchDetails,
                                mFirebaseRemoteConfig.getBoolean("isShowInterstitialAdsToMatchDetails")
                        );
                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.isShowInterstitialAdsToSeriesDetail,
                                mFirebaseRemoteConfig.getBoolean("isShowInterstitialAdsToSeriesDetail")
                        );
                        SharedHelper.putKey(
                                BaseActivity.this,
                                Constants.isShowNativeAds,
                                mFirebaseRemoteConfig.getBoolean("isShowNativeAds")
                        );
                    }
                });
            }
            @Override
            public void onError(@NonNull FirebaseRemoteConfigException error) {
                Log.d("TAG", "onError: " + error.getMessage());
            }
        });

        // Security checks
        SecurityUtils.checkSecurity();

        initView();

    }

    @Override
    protected void onStop() {
        super.onStop();
    }
    @Override
    public Activity activity() {
        return this;
    }
    private boolean checkPermission() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED;
        }
        return true;
    }

    @Override
    public void onError(Throwable throwable) {
        try {
            Log.d("onError", "onError: " + throwable.getMessage());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(LocaleHelper.onAttach(base));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        presenter.detachView();
    }

    @SuppressLint("InlinedApi")
    public void setStatusBarTransparent() {
   /*     Window window = getWindow();
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);

        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        window.setStatusBarColor(Color.TRANSPARENT);*/


        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        if (SharedHelper.getNightMode(this) == 1) {
            getWindow().getDecorView().setSystemUiVisibility(8);
            getWindow().setStatusBarColor(getResources().getColor(R.color.top_status_bar));
            return;
        }
        getWindow().setStatusBarColor(getResources().getColor(R.color.top_status_bar));
    }

    @SuppressLint("InlinedApi")
    public void setDarkLightStatsBarItem(){
        if (SharedHelper.getNightMode(this) == 0) {
            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        } else if (SharedHelper.getNightMode(this) == 1) {
            getWindow().getDecorView().setSystemUiVisibility(0);
        }
    }

    public static Map<String, Object> jsonToMap(JSONObject json) throws JSONException {
        Map<String, Object> retMap = new HashMap<String, Object>();
        if (json != JSONObject.NULL) retMap = toMap(json);
        return retMap;
    }

    public static Map<String, Object> toMap(JSONObject object) throws JSONException {
        Map<String, Object> map = new HashMap<String, Object>();
        Iterator<String> keysItr = object.keys();
        while (keysItr.hasNext()) {
            String key = keysItr.next();
            Object value = object.get(key);
            if (value instanceof JSONArray) value = toList((JSONArray) value);
            else if (value instanceof JSONObject) value = toMap((JSONObject) value);
            map.put(key, value);
        }
        return map;
    }

    public static List<Object> toList(JSONArray array) throws JSONException {
        List<Object> list = new ArrayList<Object>();
        for (int i = 0; i < array.length(); i++) {
            Object value = array.get(i);
            if (value instanceof JSONArray) value = toList((JSONArray) value);
            else if (value instanceof JSONObject) value = toMap((JSONObject) value);
            list.add(value);
        }
        return list;
    }

    public int getAge(String dobString) {

        Date date = null;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
        try {
            date = sdf.parse(dobString);
        } catch (ParseException e) {
            e.printStackTrace();
        }

        if (date == null) return 0;

        Calendar dob = Calendar.getInstance();
        Calendar today = Calendar.getInstance();

        dob.setTime(date);

        int year = dob.get(Calendar.YEAR);
        int month = dob.get(Calendar.MONTH);
        int day = dob.get(Calendar.DAY_OF_MONTH);

        dob.set(year, month + 1, day);

        int age = today.get(Calendar.YEAR) - dob.get(Calendar.YEAR);

        if (today.get(Calendar.DAY_OF_YEAR) < dob.get(Calendar.DAY_OF_YEAR)) {
            age--;
        }


        return age;
    }

    public String printJSON(Object o) {
        return new Gson().toJson(o);
    }

    public void onErrorBase(Throwable e) {


        try {
            if (e instanceof ConnectException || e instanceof UnknownHostException ||
                    e instanceof SocketTimeoutException || e instanceof NoRouteToHostException) {
                Toasty.error(this, getString(R.string.no_internet), Toast.LENGTH_SHORT).show();
            } else if (e instanceof HttpException) {
                ResponseBody responseBody = Objects.requireNonNull(((HttpException) e).response()).errorBody();
                int responseCode = Objects.requireNonNull(((HttpException) e).response()).code();
                try {
                    assert responseBody != null;
                    JSONObject jsonObject = new JSONObject(responseBody.string());
                    if (responseCode == 400 || responseCode == 405 || responseCode == 500) {
                        Toasty.error(this, getErrorMessage(jsonObject), Toast.LENGTH_SHORT).show();
                    } else if (responseCode == 404) {
                        Toasty.error(this, getErrorMessage(jsonObject), Toast.LENGTH_SHORT).show();
                    } else if (responseCode == 401) {
                        Toasty.error(this, "Unauthenticated. Please try with correct credentials", Toast.LENGTH_SHORT).show();
                    } else if (responseCode == 422) {
                        Collection<Object> values = jsonToMap(jsonObject).values();
                        if (jsonObject.has("email")) {
                            JSONArray jsonArray = jsonObject.getJSONArray("email");
                            String error = jsonArray.getString(0);
                            Toasty.error(this, error, Toast.LENGTH_SHORT).show();
                        }
                        printIfContainsValue(jsonToMap(jsonObject), values.toString()
                                .replaceAll("[\\[\\],]", ""));
                    } else if (responseCode == 520) {
                        Collection<Object> values = jsonToMap(jsonObject).values();
                        printIfContainsValue(jsonToMap(jsonObject), values.toString()
                                .replaceAll("[\\[\\],]", ""));
                    } else if (responseCode == 503) {
                        Toasty.error(this, getString(R.string.server_down), Toast.LENGTH_SHORT).show();
                    } else {
                        Toasty.error(this, getErrorMessage(jsonObject), Toast.LENGTH_SHORT).show();
                    }
                } catch (Exception exception) {
                    exception.printStackTrace();
                }
            } else {
                if (e.getCause() != null) {
                    Toast.makeText(this, e.getCause().getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        } catch (Exception e1) {
            e1.printStackTrace();
            Toast.makeText(this, e1.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    public void printIfContainsValue(Map<String, Object> mp, String value) {
        Toasty.error(this, value, Toast.LENGTH_SHORT).show();
    }

    private String getErrorMessage(JSONObject jsonObject) {
        try {
            String error;
            if (jsonObject.has("message")) error = jsonObject.getString("message");
            else if (jsonObject.has("error")) error = jsonObject.getString("error");
            else {
                error = "Happening";
            }
            return error;
        } catch (Exception e) {
            return e.getMessage();
        }
    }


}
