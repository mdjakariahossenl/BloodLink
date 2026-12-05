package com.bloodlink.app.network;

import com.bloodlink.app.model.BloodRequest;
import com.bloodlink.app.model.ChangePasswordRequest;
import com.bloodlink.app.model.DonorModel;
import com.bloodlink.app.model.LoginRequest;
import com.bloodlink.app.model.ProfileRequest;
import com.bloodlink.app.model.RegisterRequest;

import java.util.List;
import java.util.Map;
import com.bloodlink.app.model.ProfileRequest;
import com.bloodlink.app.model.RequestHistoryModel;
import com.bloodlink.app.model.RequestModel;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {

    // Register
    @POST("api/register")
    Call<Map<String, Object>> registerUser(
            @Body RegisterRequest request
    );

    // Login
    @POST("api/login")
    Call<Map<String, Object>> loginUser(
            @Body LoginRequest request
    );

    // Save / Update Blood Information
    @POST("api/blood/save")
    Call<Map<String, Object>> saveBlood(
            @Body BloodRequest request
    );

    // Load Blood Information
    @GET("api/blood/{userId}")
    Call<Map<String, Object>> getBlood(
            @Path("userId") int userId
    );

    // Search Donor
    @GET("api/search")
    Call<List<DonorModel>> searchDonor(
            @Query("bloodGroup") String bloodGroup,
            @Query("district") String district
    );
    @POST("api/request/send")
    Call<Map<String,Object>> sendRequest(

            @Query("receiverId") int receiverId,
            @Query("donorId") int donorId

    );
    @GET("api/request/donor/{donorId}")
    Call<List<Map<String,Object>>> getRequests(

            @Path("donorId") int donorId

    );

    @GET("api/request/count/{donorId}")
    Call<Map<String,Object>> getPendingCount(

            @Path("donorId") int donorId

    );
    @POST("api/profile/update")
    Call<Map<String,Object>> updateProfile(

            @Body ProfileRequest request

    );

    @GET("api/profile/{userId}")
    Call<Map<String,Object>> getProfile(

            @Path("userId") int userId

    );
    @GET("api/dashboard/donor/{userId}")
    Call<Map<String,Object>> getDonorDashboard(

            @Path("userId") int userId

    );

    @GET("api/request/donor/{donorId}")
    Call<List<RequestModel>> getDonorRequests(
            @Path("donorId") int donorId
    );

    @POST("api/request/accept/{requestId}")
    Call<Map<String,Object>> acceptRequest(
            @Path("requestId") int requestId
    );

    @POST("api/request/reject/{requestId}")
    Call<Map<String,Object>> rejectRequest(
            @Path("requestId") int requestId
    );
    @GET("api/request/receiver/{receiverId}")
    Call<List<RequestHistoryModel>> getRequestHistory(
            @Path("receiverId") int receiverId
    );
    @POST("api/blood/availability")
    Call<Map<String,Object>> updateAvailability(

            @Query("userId") int userId,

            @Query("available") int available

    );

    @POST("api/changePassword")
    Call<Map<String,Object>> changePassword(

            @Body ChangePasswordRequest request

    );

    @GET("api/receiver/dashboard/{userId}")
    Call<Map<String,Object>> getReceiverDashboard(
            @Path("userId") int userId);

    @FormUrlEncoded
    @POST("api/forgot-password")
    Call<Map<String,Object>> forgotPassword(

            @Field("email") String email,

            @Field("password") String password

    );

}