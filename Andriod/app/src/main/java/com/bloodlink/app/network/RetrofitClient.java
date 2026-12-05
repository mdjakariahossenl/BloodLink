package com.bloodlink.app.network;

import com.bloodlink.app.BuildConfig;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {



    private static final String BASE_URL = BuildConfig.API_BASE_URL;

    private static Retrofit retrofit;

    public static ApiService getApi(){

        if(retrofit==null){

            retrofit = new Retrofit.Builder()

                    .baseUrl(BASE_URL)

                    .addConverterFactory(
                            GsonConverterFactory.create())

                    .build();

        }

        return retrofit.create(ApiService.class);

    }

}