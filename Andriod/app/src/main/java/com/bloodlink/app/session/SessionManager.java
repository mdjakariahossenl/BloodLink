package com.bloodlink.app.session;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private static final String PREF_NAME = "BloodLinkSession";

    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_ROLE = "role";
    private static final String KEY_LOGIN = "is_login";

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    public SessionManager(Context context){

        preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = preferences.edit();

    }

    // Save Login Session
    public void saveLoginSession(int userId,String email,String role){

        editor.putBoolean(KEY_LOGIN,true);
        editor.putInt(KEY_USER_ID,userId);
        editor.putString(KEY_EMAIL,email);
        editor.putString(KEY_ROLE,role);

        editor.apply();

    }

    // Check Login
    public boolean isLoggedIn(){

        return preferences.getBoolean(KEY_LOGIN,false);

    }

    // Get User ID
    public int getUserId(){

        return preferences.getInt(KEY_USER_ID,-1);

    }

    // Get Email
    public String getEmail(){

        return preferences.getString(KEY_EMAIL,"");

    }

    // Get Role
    public String getRole(){

        return preferences.getString(KEY_ROLE,"");

    }

    // Logout
    public void logout(){

        editor.clear();
        editor.apply();

    }

}