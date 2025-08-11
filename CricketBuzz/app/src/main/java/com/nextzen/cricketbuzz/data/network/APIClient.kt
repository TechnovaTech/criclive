package com.nextzen.cricketbuzz.data.network

import android.annotation.SuppressLint
import android.util.Log
import com.nextzen.cricketbuzz.data.models.matchDetails.commentary.CommentaryModel
import com.nextzen.cricketbuzz.shared.Constants
import com.google.gson.GsonBuilder
import okhttp3.*
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import java.io.IOException
import java.security.SecureRandom
import java.security.cert.X509Certificate
import java.util.concurrent.TimeUnit
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManager
import javax.net.ssl.X509TrustManager

object APIClient {

    private var retrofit: Retrofit? = null

    @JvmStatic
    var mBaseUrl: String = ""
    @JvmStatic
    var mApiKey: String = ""

    @JvmStatic
    fun getAPIClient(): ApiInterface {
        if (retrofit == null) {
            val gson = GsonBuilder()
                .registerTypeAdapter(CommentaryModel::class.java, CommentaryModel.ScoreStateDeserializer())
                .create()

            retrofit = Retrofit.Builder()
                .baseUrl(Constants.mBaseUrl)
                .client(createTrustingOkHttpClient())
                .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build()
        }
        return retrofit!!.create(ApiInterface::class.java)
    }

    private fun createTrustingOkHttpClient(): OkHttpClient {
        val interceptor = HttpLoggingInterceptor()
        interceptor.setLevel(HttpLoggingInterceptor.Level.BODY)

        return try {
            val x509TrustManager = @SuppressLint("CustomX509TrustManager")
            object : X509TrustManager {
                @SuppressLint("TrustAllX509TrustManager")
                override fun checkClientTrusted(chain: Array<X509Certificate>, authType: String) {}
                @SuppressLint("TrustAllX509TrustManager")
                override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {}
                override fun getAcceptedIssuers(): Array<X509Certificate> = arrayOf()
            }

            val trustAllCerts = arrayOf<TrustManager>(x509TrustManager)
            val sslContext = SSLContext.getInstance("SSL")
            sslContext.init(null, trustAllCerts, SecureRandom())

            val certificatePinner = CertificatePinner.Builder()
                .add("sportsapi360.com", "sha256/c0d0b8b200ac32a79107d5f6130363c23d1e3a7b8c8bde38d1c6200b442366b7")
                .build()

            OkHttpClient.Builder()
                .sslSocketFactory(sslContext.socketFactory, x509TrustManager)
                .hostnameVerifier { _, _ -> true }
                .addNetworkInterceptor(AddHeaderInterceptor())
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .retryOnConnectionFailure(true)
                .certificatePinner(CertificatePinner.DEFAULT)
                .addInterceptor(LoggingInterceptor())
                .build()
        } catch (e: Exception) {
            throw RuntimeException(e)
        }
    }

    private class LoggingInterceptor : Interceptor {
        @Throws(IOException::class)
        @SuppressLint("LongLogTag")
        override fun intercept(chain: Interceptor.Chain): Response {
            val request = chain.request()
           // Log.d("🔥 NEXTZEN 🔥", "Sending request ${request.url} on ${chain.connection()}${request.headers}")
            return chain.proceed(request)
        }
    }

    private class AddHeaderInterceptor : Interceptor {
        @Throws(IOException::class)
        override fun intercept(chain: Interceptor.Chain): Response {
            val builder = chain.request().newBuilder()
            builder.addHeader("X-Authorization", Constants.mApiKey)
            builder.addHeader("x-app-key", Constants.mApiKey)
            builder.addHeader("auth-key", Constants.mApiKey)
            builder.addHeader("x-rapidapi-key", Constants.mApiKey)
            builder.addHeader("x-rapidapi-host", "cricket-api16.p.rapidapi.com")
            return chain.proceed(builder.build())
        }
    }
}
