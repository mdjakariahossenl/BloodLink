package com.bloodlink.app.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

import com.bloodlink.app.model.DonorModel;
public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "BloodLink.db";
    private static final int DATABASE_VERSION = 2;

    // ==========================
    // USER TABLE
    // ==========================

    public static final String TABLE_USERS = "users";

    public static final String USER_ID = "id";
    public static final String USER_NAME = "name";
    public static final String USER_EMAIL = "email";
    public static final String USER_PHONE = "phone";
    public static final String USER_PASSWORD = "password";
    public static final String USER_ROLE = "role";

    // ==========================
// REQUEST TABLE
// ==========================

    public static final String TABLE_REQUEST = "requests";

    public static final String REQUEST_ID = "id";
    public static final String REQUEST_DONOR_ID = "donor_id";
    public static final String REQUEST_RECEIVER_ID = "receiver_id";
    public static final String REQUEST_STATUS = "status";

    // ==========================
    // BLOOD INFO TABLE
    // ==========================

    public static final String TABLE_BLOOD = "blood_info";

    public static final String BLOOD_ID = "id";
    public static final String BLOOD_USER_ID = "user_id";
    public static final String BLOOD_GROUP = "blood_group";
    public static final String BLOOD_PHONE = "phone";
    public static final String BLOOD_DISTRICT = "district";
    public static final String BLOOD_ADDRESS = "address";
    public static final String BLOOD_AVAILABLE = "available";

    // ==========================
    // LOCATION TABLE
    // ==========================

    public static final String TABLE_LOCATION = "locations";


    public static final String LOCATION_ID = "id";
    public static final String LOCATION_USER_ID = "user_id";
    public static final String LATITUDE = "latitude";
    public static final String LONGITUDE = "longitude";
    public static final String LOCATION_ADDRESS = "address";

    // ==========================
// REQUEST TABLE
// ==========================



    public DatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String CREATE_USERS_TABLE =
                "CREATE TABLE " + TABLE_USERS + "(" +
                        USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                        USER_NAME + " TEXT," +
                        USER_EMAIL + " TEXT UNIQUE," +
                        USER_PHONE + " TEXT," +
                        USER_PASSWORD + " TEXT," +
                        USER_ROLE + " TEXT" +
                        ")";

        String CREATE_BLOOD_TABLE =
                "CREATE TABLE " + TABLE_BLOOD + "(" +
                        BLOOD_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                        BLOOD_USER_ID + " INTEGER," +
                        BLOOD_GROUP + " TEXT," +
                        BLOOD_PHONE + " TEXT," +
                        BLOOD_DISTRICT + " TEXT," +
                        BLOOD_ADDRESS + " TEXT," +
                        BLOOD_AVAILABLE + " INTEGER" +
                        ")";

        String CREATE_LOCATION_TABLE =
                "CREATE TABLE " + TABLE_LOCATION + "(" +
                        LOCATION_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                        LOCATION_USER_ID + " INTEGER," +
                        LATITUDE + " REAL," +
                        LONGITUDE + " REAL," +
                        LOCATION_ADDRESS + " TEXT" +
                        ")";
        String CREATE_REQUEST_TABLE =
                "CREATE TABLE " + TABLE_REQUEST + "(" +
                        REQUEST_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                        REQUEST_DONOR_ID + " INTEGER," +
                        REQUEST_RECEIVER_ID + " INTEGER," +
                        REQUEST_STATUS + " TEXT" +
                        ")";

        db.execSQL(CREATE_USERS_TABLE);
        db.execSQL(CREATE_BLOOD_TABLE);
        db.execSQL(CREATE_LOCATION_TABLE);
        db.execSQL(CREATE_REQUEST_TABLE);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BLOOD);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOCATION);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REQUEST);


        onCreate(db);
    }
    // ==========================
// INSERT USER
// ==========================

    public boolean insertUser(String name,
                              String email,
                              String phone,
                              String password,
                              String role) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(USER_NAME, name);
        values.put(USER_EMAIL, email);
        values.put(USER_PHONE, phone);
        values.put(USER_PASSWORD, password);
        values.put(USER_ROLE, role);

        long result = db.insert(TABLE_USERS, null, values);

        db.close();

        return result != -1;
    }
    // ==========================
// CHECK EMAIL
// ==========================

    public boolean isEmailExists(String email) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(

                "SELECT * FROM " + TABLE_USERS +
                        " WHERE " + USER_EMAIL + "=?",

                new String[]{email});

        boolean exists = cursor.getCount() > 0;

        cursor.close();

        db.close();

        return exists;
    }
    // ==========================
// CHECK LOGIN
// ==========================

    public boolean checkLogin(String email, String password) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(

                "SELECT * FROM " + TABLE_USERS +
                        " WHERE " + USER_EMAIL + "=? AND " +
                        USER_PASSWORD + "=?",

                new String[]{email, password});

        boolean success = cursor.getCount() > 0;

        cursor.close();
        db.close();

        return success;
    }
    // ==========================
// GET USER ROLE
// ==========================

    public String getUserRole(String email) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(

                "SELECT " + USER_ROLE +
                        " FROM " + TABLE_USERS +
                        " WHERE " + USER_EMAIL + "=?",

                new String[]{email});

        String role = "";

        if (cursor.moveToFirst()) {
            role = cursor.getString(0);
        }

        cursor.close();
        db.close();

        return role;
    }
    // ==========================
// GET USER ID
// ==========================

    public int getUserId(String email){

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(

                "SELECT " + USER_ID +
                        " FROM " + TABLE_USERS +
                        " WHERE " + USER_EMAIL + "=?",

                new String[]{email});

        int id = -1;

        if(cursor.moveToFirst()){

            id = cursor.getInt(0);

        }

        cursor.close();
        db.close();

        return id;

    }
    // ==========================
// INSERT BLOOD INFO
// ==========================

    public boolean insertBloodInfo(int userId,
                                   String bloodGroup,
                                   String phone,
                                   String district,
                                   String address,
                                   int available) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(BLOOD_USER_ID, userId);
        values.put(BLOOD_GROUP, bloodGroup);
        values.put(BLOOD_PHONE, phone);
        values.put(BLOOD_DISTRICT, district);
        values.put(BLOOD_ADDRESS, address);
        values.put(BLOOD_AVAILABLE, available);

        long result = db.insert(TABLE_BLOOD, null, values);

        db.close();

        return result != -1;
    }
    // ==========================
// CHECK BLOOD INFO
// ==========================

    public boolean isBloodInfoExists(int userId){

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(

                "SELECT * FROM " + TABLE_BLOOD +
                        " WHERE " + BLOOD_USER_ID + "=?",

                new String[]{String.valueOf(userId)});

        boolean exists = cursor.getCount() > 0;

        cursor.close();
        db.close();

        return exists;
    }
    // ==========================
// UPDATE BLOOD INFO
// ==========================

    public boolean updateBloodInfo(int userId,
                                   String bloodGroup,
                                   String phone,
                                   String district,
                                   String address,
                                   int available){

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(BLOOD_GROUP,bloodGroup);
        values.put(BLOOD_PHONE,phone);
        values.put(BLOOD_DISTRICT,district);
        values.put(BLOOD_ADDRESS,address);
        values.put(BLOOD_AVAILABLE,available);

        int result = db.update(
                TABLE_BLOOD,
                values,
                BLOOD_USER_ID + "=?",
                new String[]{String.valueOf(userId)}
        );

        db.close();

        return result > 0;

    }

    // ==========================
// SAVE LOCATION
// ==========================

    public boolean saveLocation(int userId,
                                double latitude,
                                double longitude,
                                String address){

        SQLiteDatabase db = this.getWritableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_LOCATION +
                        " WHERE " + LOCATION_USER_ID + "=?",
                new String[]{String.valueOf(userId)}
        );

        ContentValues values = new ContentValues();

        values.put(LOCATION_USER_ID, userId);
        values.put(LATITUDE, latitude);
        values.put(LONGITUDE, longitude);
        values.put(LOCATION_ADDRESS, address);

        long result;

        if(cursor.moveToFirst()){

            result = db.update(
                    TABLE_LOCATION,
                    values,
                    LOCATION_USER_ID + "=?",
                    new String[]{String.valueOf(userId)}
            );

        }else{

            result = db.insert(TABLE_LOCATION,null,values);

        }

        cursor.close();
        db.close();

        return result != -1;

    }
    // ==========================
// GET LOCATION
// ==========================

    public Cursor getLocation(int userId){

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(

                "SELECT * FROM " + TABLE_LOCATION +
                        " WHERE " + LOCATION_USER_ID + "=?",

                new String[]{String.valueOf(userId)}

        );

    }

    // ==========================
// GET DONOR LOCATION
// ==========================

    public Cursor getDonorLocation(int userId){

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(

                "SELECT latitude, longitude FROM " + TABLE_LOCATION +
                        " WHERE " + LOCATION_USER_ID + "=?",

                new String[]{String.valueOf(userId)}

        );

    }
    // ==========================
// INSERT REQUEST
// ==========================

    public boolean insertRequest(int donorId,
                                 int receiverId){

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(REQUEST_DONOR_ID, donorId);
        values.put(REQUEST_RECEIVER_ID, receiverId);
        values.put(REQUEST_STATUS, "Pending");

        long result = db.insert(TABLE_REQUEST, null, values);

        db.close();

        return result != -1;
    }

// ==========================
// CHECK REQUEST
// ==========================

    public boolean isRequestExists(int donorId,
                                   int receiverId){

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(

                "SELECT * FROM " + TABLE_REQUEST +
                        " WHERE " +
                        REQUEST_DONOR_ID + "=? AND " +
                        REQUEST_RECEIVER_ID + "=?",

                new String[]{
                        String.valueOf(donorId),
                        String.valueOf(receiverId)
                });

        boolean exists = cursor.getCount() > 0;

        cursor.close();
        db.close();

        return exists;

    }

// ==========================
// UPDATE REQUEST STATUS
// ==========================

    public boolean updateRequestStatus(int requestId,
                                       String status){

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(REQUEST_STATUS,status);

        int result = db.update(

                TABLE_REQUEST,
                values,
                REQUEST_ID + "=?",
                new String[]{String.valueOf(requestId)}

        );

        db.close();

        return result>0;

    }
    // ==========================
// GET DONOR REQUESTS
// ==========================

    public Cursor getRequestsByDonor(int donorId){

        SQLiteDatabase db = this.getReadableDatabase();

        String query =
                "SELECT r.id,u.name,u.phone,r.status " +
                        "FROM requests r " +
                        "INNER JOIN users u " +
                        "ON r.receiver_id=u.id " +
                        "WHERE r.donor_id=?";

        return db.rawQuery(
                query,
                new String[]{String.valueOf(donorId)}
        );

    }
    // ==========================
// GET RECEIVER REQUESTS
// ==========================

    public Cursor getRequestsByReceiver(int receiverId){

        SQLiteDatabase db = this.getReadableDatabase();

        String query =
                "SELECT r.id,u.name,u.phone,r.status " +
                        "FROM requests r " +
                        "INNER JOIN users u " +
                        "ON r.donor_id=u.id " +
                        "WHERE r.receiver_id=?";

        return db.rawQuery(
                query,
                new String[]{String.valueOf(receiverId)}
        );

    }
    // ==========================
// GET BLOOD INFO
// ==========================

    // ==========================
// GET BLOOD INFO
// ==========================

    public Cursor getBloodInfo(int userId){

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(

                "SELECT * FROM " + TABLE_BLOOD +
                        " WHERE " + BLOOD_USER_ID + "=?",

                new String[]{String.valueOf(userId)}

        );

    }

    // ==========================
// TOTAL DONORS
// ==========================

    public int getTotalDonors() {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + TABLE_BLOOD,
                null);

        int total = 0;

        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }

        cursor.close();
        db.close();

        return total;
    }

    // ==========================
// PENDING REQUESTS
// ==========================

    public int getPendingRequests(int donorId) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(

                "SELECT COUNT(*) FROM " + TABLE_REQUEST +
                        " WHERE " +
                        REQUEST_DONOR_ID + "=? AND " +
                        REQUEST_STATUS + "=?",

                new String[]{
                        String.valueOf(donorId),
                        "Pending"
                });

        int total = 0;

        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }

        cursor.close();
        db.close();

        return total;
    }
    // ==========================
// SEND BLOOD REQUEST
// ==========================

    public boolean sendBloodRequest(int donorId, int receiverId) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(REQUEST_DONOR_ID, donorId);
        values.put(REQUEST_RECEIVER_ID, receiverId);
        values.put(REQUEST_STATUS, "Pending");

        long result = db.insert(TABLE_REQUEST, null, values);

        db.close();

        return result != -1;
    }

    public int getAcceptedRequests(int donorId) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(

                "SELECT COUNT(*) FROM " + TABLE_REQUEST +
                        " WHERE " +
                        REQUEST_DONOR_ID + "=? AND " +
                        REQUEST_STATUS + "=?",

                new String[]{
                        String.valueOf(donorId),
                        "Accepted"
                });

        int total = 0;

        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }

        cursor.close();
        db.close();

        return total;
    }

    public int getRejectedRequests(int donorId) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(

                "SELECT COUNT(*) FROM " + TABLE_REQUEST +
                        " WHERE " +
                        REQUEST_DONOR_ID + "=? AND " +
                        REQUEST_STATUS + "=?",

                new String[]{
                        String.valueOf(donorId),
                        "Rejected"
                });

        int total = 0;

        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }

        cursor.close();
        db.close();

        return total;
    }
    // ==========================
// SEND BLOOD REQUEST
// ==========================


    // ==========================
// GET DONOR REQUESTS
// ==========================

    public Cursor getDonorRequests(int donorId){

        SQLiteDatabase db = this.getReadableDatabase();

        String query =
                "SELECT r.id,u.name,u.phone,r.status " +
                        "FROM requests r " +
                        "INNER JOIN users u " +
                        "ON r.receiver_id=u.id " +
                        "WHERE r.donor_id=?";

        return db.rawQuery(query,
                new String[]{String.valueOf(donorId)});
    }
    public boolean acceptRequest(int requestId){

        SQLiteDatabase db=this.getWritableDatabase();

        ContentValues values=new ContentValues();

        values.put(REQUEST_STATUS,"Accepted");

        int result=db.update(
                TABLE_REQUEST,
                values,
                REQUEST_ID+"=?",
                new String[]{String.valueOf(requestId)}
        );

        db.close();

        return result>0;

    }


    // ==========================
// RECEIVER REQUEST HISTORY
// ==========================

    public Cursor getReceiverRequests(int receiverId){

        SQLiteDatabase db = this.getReadableDatabase();

        String query =
                "SELECT r.id,u.name,b.blood_group,u.phone,r.status " +
                        "FROM requests r " +
                        "INNER JOIN users u ON r.donor_id=u.id " +
                        "INNER JOIN blood_info b ON b.user_id=u.id " +
                        "WHERE r.receiver_id=?";

        return db.rawQuery(
                query,
                new String[]{String.valueOf(receiverId)}
        );

    }

    // ==========================
// SEARCH DONOR
// ==========================

    public Cursor searchDonor(String bloodGroup,String district){

        SQLiteDatabase db=this.getReadableDatabase();

        String query=

                "SELECT u.id,u.name,b.blood_group,b.phone,b.district,b.address " +
                        "FROM users u " +
                        "INNER JOIN blood_info b " +
                        "ON u.id=b.user_id " +
                        "WHERE b.blood_group=? " +
                        "AND b.district=? " +
                        "AND b.available=1";

        return db.rawQuery(query,

                new String[]{
                        bloodGroup,
                        district
                });

    }
    public boolean rejectRequest(int requestId) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(REQUEST_STATUS, "Rejected");

        int result = db.update(
                TABLE_REQUEST,
                values,
                REQUEST_ID + "=?",
                new String[]{String.valueOf(requestId)}
        );

        db.close();

        return result > 0;
    }
    public Cursor getUser(int userId) {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(

                "SELECT " +
                        USER_NAME + "," +
                        USER_EMAIL + "," +
                        USER_PHONE +
                        " FROM " + TABLE_USERS +
                        " WHERE " + USER_ID + "=?",

                new String[]{String.valueOf(userId)}

        );

    }public boolean updateUser(int userId,
                               String name,
                               String phone) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(USER_NAME, name);
        values.put(USER_PHONE, phone);

        int result = db.update(
                TABLE_USERS,
                values,
                USER_ID + "=?",
                new String[]{String.valueOf(userId)}
        );

        db.close();

        return result > 0;
    }
    public boolean changePassword(int userId,
                                  String currentPassword,
                                  String newPassword) {

        SQLiteDatabase db = this.getWritableDatabase();

        Cursor cursor = db.rawQuery(

                "SELECT * FROM " + TABLE_USERS +
                        " WHERE " +
                        USER_ID + "=? AND " +
                        USER_PASSWORD + "=?",

                new String[]{
                        String.valueOf(userId),
                        currentPassword
                });

        if (!cursor.moveToFirst()) {

            cursor.close();
            db.close();

            return false;

        }

        cursor.close();

        ContentValues values = new ContentValues();

        values.put(USER_PASSWORD, newPassword);

        int result = db.update(
                TABLE_USERS,
                values,
                USER_ID + "=?",
                new String[]{String.valueOf(userId)}
        );

        db.close();

        return result > 0;
    }
    public boolean resetPassword(String email,
                                 String newPassword){

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(USER_PASSWORD,newPassword);

        int result = db.update(
                TABLE_USERS,
                values,
                USER_EMAIL + "=?",
                new String[]{email}
        );

        db.close();

        return result > 0;

    }
    public boolean isEmailRegistered(String email){

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(

                "SELECT * FROM " + TABLE_USERS +
                        " WHERE " + USER_EMAIL + "=?",

                new String[]{email});

        boolean exists = cursor.moveToFirst();

        cursor.close();
        db.close();

        return exists;

    }
    public int getTotalRequestsSent(int receiverId){

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(

                "SELECT COUNT(*) FROM " + TABLE_REQUEST +
                        " WHERE " + REQUEST_RECEIVER_ID + "=?",

                new String[]{String.valueOf(receiverId)}
        );

        int total = 0;

        if(cursor.moveToFirst()){
            total = cursor.getInt(0);
        }

        cursor.close();
        db.close();

        return total;

    }
    public int getReceiverPendingRequests(int receiverId){

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(

                "SELECT COUNT(*) FROM " + TABLE_REQUEST +
                        " WHERE " +
                        REQUEST_RECEIVER_ID + "=? AND " +
                        REQUEST_STATUS + "='Pending'",

                new String[]{String.valueOf(receiverId)}
        );

        int total = 0;

        if(cursor.moveToFirst()){
            total = cursor.getInt(0);
        }

        cursor.close();
        db.close();

        return total;

    }
    public int getReceiverAcceptedRequests(int receiverId){

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(

                "SELECT COUNT(*) FROM " + TABLE_REQUEST +
                        " WHERE " +
                        REQUEST_RECEIVER_ID + "=? AND " +
                        REQUEST_STATUS + "='Accepted'",

                new String[]{String.valueOf(receiverId)}
        );

        int total = 0;

        if(cursor.moveToFirst()){
            total = cursor.getInt(0);
        }

        cursor.close();
        db.close();

        return total;

    }
    public int getReceiverRejectedRequests(int receiverId){

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(

                "SELECT COUNT(*) FROM " + TABLE_REQUEST +
                        " WHERE " +
                        REQUEST_RECEIVER_ID + "=? AND " +
                        REQUEST_STATUS + "='Rejected'",

                new String[]{String.valueOf(receiverId)}
        );

        int total = 0;

        if(cursor.moveToFirst()){
            total = cursor.getInt(0);
        }

        cursor.close();
        db.close();

        return total;

    }

    public boolean updateAvailability(int userId, int available){

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(BLOOD_AVAILABLE, available);

        int result = db.update(
                TABLE_BLOOD,
                values,
                BLOOD_USER_ID + "=?",
                new String[]{String.valueOf(userId)}
        );

        db.close();

        return result > 0;
    }

    public int getAvailability(int userId){

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT " + BLOOD_AVAILABLE +
                        " FROM " + TABLE_BLOOD +
                        " WHERE " + BLOOD_USER_ID + "=?",
                new String[]{String.valueOf(userId)}
        );

        int available = 1;

        if(cursor.moveToFirst()){
            available = cursor.getInt(0);
        }

        cursor.close();
        db.close();

        return available;
    }


    // ==========================
// SEARCH DONORS
// ==========================

    public List<DonorModel> searchDonors(String bloodGroup, String district) {

        List<DonorModel> donorList = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        String query =
                "SELECT u.id, u.name, b.blood_group, b.phone, b.district, b.address " +
                        "FROM " + TABLE_USERS + " u " +
                        "INNER JOIN " + TABLE_BLOOD + " b " +
                        "ON u.id = b.user_id " +
                        "WHERE u.role=? " +
                        "AND b.blood_group=? " +
                        "AND b.district=? " +
                        "AND b.available=1";

        Cursor cursor = db.rawQuery(query,
                new String[]{
                        "Donor",
                        bloodGroup,
                        district
                });

        if (cursor.moveToFirst()) {

            do {

                donorList.add(new DonorModel(

                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5)

                ));

            } while (cursor.moveToNext());

        }

        cursor.close();
        db.close();

        return donorList;

    }
}