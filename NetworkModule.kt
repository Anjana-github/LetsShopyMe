package com.example.letsshopyme.di

import com.example.letsshopyme.data.remote.ShopApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

/**
 * STEP 1: This Hilt module tells the DI container HOW to build our
 * networking objects (OkHttpClient, Retrofit, ShopApiService).
 *
 * @InstallIn(SingletonComponent::class) means every object provided
 * here lives as long as the whole app process — exactly right for a
 * shared HTTP client.
 */
@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val BASE_URL = "https://fakestoreapi.com/"

    /**
     * STEP 2: A logging interceptor so we can see request/response
     * bodies in Logcat while developing. (BODY level — verbose.)
     */
    @Provides
    @Singleton
    fun provideLoggingInterceptor(): HttpLoggingInterceptor {
        return HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
    }

    /**
     * STEP 3: OkHttpClient is the actual engine that sends HTTP
     * requests over the network. We attach the logging interceptor
     * and set sensible timeouts.
     */
    @Provides
    @Singleton
    fun provideOkHttpClient(loggingInterceptor: HttpLoggingInterceptor): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()
    }

    /**
     * STEP 4: Retrofit wraps OkHttp and turns our ShopApiService
     * interface into a real, callable implementation. GsonConverterFactory
     * handles JSON <-> Kotlin object conversion automatically.
     */
    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    /**
     * STEP 5: Finally, ask Retrofit to generate the real
     * implementation of our ShopApiService interface.
     */
    @Provides
    @Singleton
    fun provideShopApiService(retrofit: Retrofit): ShopApiService {
        return retrofit.create(ShopApiService::class.java)
    }
}
