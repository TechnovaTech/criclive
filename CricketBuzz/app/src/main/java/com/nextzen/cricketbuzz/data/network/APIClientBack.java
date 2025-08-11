/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.data.network;


import android.annotation.SuppressLint;
import android.util.Log;

import androidx.annotation.NonNull;

import com.nextzen.cricketbuzz.data.models.matchDetails.commentary.CommentaryModel;
import com.nextzen.cricketbuzz.shared.Constants;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import okhttp3.CertificatePinner;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

public class APIClientBack {


    private static Retrofit retrofit = null;

    public static String mBaseUrl = "";
    public static String mApiKey = "";


    public static ApiInterface getAPIClient() {



        if (retrofit == null) {
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(CommentaryModel.class, new CommentaryModel.ScoreStateDeserializer())
                    .create();

            retrofit = new Retrofit
                    .Builder()
                    .baseUrl(Constants.mBaseUrl)
                    .client(createTrustingOkHttpClient())
                    .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                    .addConverterFactory(GsonConverterFactory.create(gson))
                    .build();

        }
        return retrofit.create(ApiInterface.class);
    }

    private static OkHttpClient createTrustingOkHttpClient() {
        HttpLoggingInterceptor interceptor = new HttpLoggingInterceptor();
        interceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        try {
            @SuppressLint("CustomX509TrustManager")
            X509TrustManager x509TrustManager = new X509TrustManager() {
                @SuppressLint("TrustAllX509TrustManager")
                @Override
                public void checkClientTrusted(java.security.cert.X509Certificate[] chain, String authType) {
                }

                @SuppressLint("TrustAllX509TrustManager")
                @Override
                public void checkServerTrusted(java.security.cert.X509Certificate[] chain, String authType) {
                }

                @Override
                public java.security.cert.X509Certificate[] getAcceptedIssuers() {
                    return new java.security.cert.X509Certificate[]{};
                }
            };
            final TrustManager[] trustAllCerts = new TrustManager[]{
                    x509TrustManager
            };
            final SSLContext sslContext = SSLContext.getInstance("SSL");
            sslContext.init(null, trustAllCerts, new java.security.SecureRandom());

            CertificatePinner certificatePinner = new CertificatePinner.Builder()
                    .add("sportsapi360.com", "sha256/c0d0b8b200ac32a79107d5f6130363c23d1e3a7b8c8bde38d1c6200b442366b7")
                    .build();

            return new OkHttpClient.Builder()
                    .sslSocketFactory(sslContext.getSocketFactory(), x509TrustManager)
                    .hostnameVerifier((hostname, session) -> true)
                    .addNetworkInterceptor(new AddHeaderInterceptor())
                    .readTimeout(10, TimeUnit.SECONDS)
                    .writeTimeout(10, TimeUnit.SECONDS)
                    .retryOnConnectionFailure(true)
                    .certificatePinner(CertificatePinner.DEFAULT)
                    .addInterceptor(new LoggingInterceptor())
                    .build();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    static class LoggingInterceptor implements Interceptor {
        @NonNull
        @SuppressLint("LongLogTag")
        @Override public Response intercept(Chain chain) throws IOException {
            Request request = chain.request();

            Log.d("\uD83D\uDD25 NEXTZEN \uD83D\uDD25", String.format("Sending request %s on %s%n%s",request.url(), chain.connection(), request.headers()));
            return chain.proceed(request);
        }
    }
    private static class AddHeaderInterceptor implements Interceptor {
        @NonNull
        @Override
        public Response intercept(@NonNull Chain chain) throws IOException {
            Request.Builder builder = chain.request().newBuilder();
            builder.addHeader("X-Authorization", Constants.mApiKey);
            builder.addHeader("x-app-key", Constants.mApiKey);
            builder.addHeader("auth-key", Constants.mApiKey);
            return chain.proceed(builder.build());

        }
    }
}