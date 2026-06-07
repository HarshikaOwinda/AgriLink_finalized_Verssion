package com.s23010260.agrilink2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // ================= DATABASE INFO =================
    public static final String DATABASE_NAME = "AgriLink.db";
    public static final int DATABASE_VERSION = 6;

    // ================= USERS TABLE =================
    public static final String TABLE_USERS = "users";
    public static final String COL_USER_ID = "id";
    public static final String COL_EMAIL = "email";
    public static final String COL_PASSWORD = "password";
    public static final String COL_ROLE = "role";

    // ================= POSTS TABLE =================
    public static final String TABLE_POSTS = "posts";
    public static final String COL_POST_ID = "id";
    public static final String COL_USER_ID_FK = "user_id";
    public static final String COL_PRODUCT_NAME = "product_name";
    public static final String COL_QUANTITY = "quantity";
    public static final String COL_PRICE = "price";
    public static final String COL_ADDRESS = "address";
    public static final String COL_PHONE = "phone";
    public static final String COL_LATITUDE = "latitude";
    public static final String COL_LONGITUDE = "longitude";
    public static final String COL_IMAGE = "image";
    public static final String COL_STATUS = "status";

    // ================= CROP TIPS TABLE =================
    public static final String TABLE_CROP_TIPS = "crop_tips";
    public static final String COL_TIP_ID = "id";
    public static final String COL_TIP_TITLE = "title";
    public static final String COL_TIP_DESCRIPTION = "description";

    // ================= FARM LOCATIONS TABLE =================
    public static final String TABLE_FARM_LOCATIONS = "farm_locations";

    public static final String COL_LOCATION_ID = "location_id";
    public static final String COL_LOCATION_NAME = "location_name";
    public static final String COL_LOCATION_DESCRIPTION = "location_description";
    public static final String COL_LOCATION_LATITUDE = "location_latitude";
    public static final String COL_LOCATION_LONGITUDE = "location_longitude";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // ================= CREATE TABLES =================
    @Override
    public void onCreate(SQLiteDatabase db) {

        // ---------- USERS TABLE ----------
        String createUsers =
                "CREATE TABLE " + TABLE_USERS + " (" +
                        COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COL_EMAIL + " TEXT UNIQUE, " +
                        COL_PASSWORD + " TEXT, " +
                        COL_ROLE + " TEXT)";

        db.execSQL(createUsers);

        // ---------- POSTS TABLE ----------
        String createPosts =
                "CREATE TABLE " + TABLE_POSTS + " (" +
                        COL_POST_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COL_USER_ID_FK + " INTEGER, " +
                        COL_PRODUCT_NAME + " TEXT, " +
                        COL_QUANTITY + " INTEGER, " +
                        COL_PRICE + " REAL, " +
                        COL_ADDRESS + " TEXT, " +
                        COL_PHONE + " TEXT, " +
                        COL_LATITUDE + " REAL, " +
                        COL_LONGITUDE + " REAL, " +
                        COL_IMAGE + " TEXT, " +
                        COL_STATUS + " TEXT DEFAULT 'PUBLISHED', " +
                        "FOREIGN KEY(" + COL_USER_ID_FK + ") REFERENCES " +
                        TABLE_USERS + "(" + COL_USER_ID + "))";

        db.execSQL(createPosts);

        // ---------- CROP TIPS TABLE ----------
        String createCropTips =
                "CREATE TABLE " + TABLE_CROP_TIPS + " (" +
                        COL_TIP_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COL_TIP_TITLE + " TEXT, " +
                        COL_TIP_DESCRIPTION + " TEXT)";

        db.execSQL(createCropTips);

        // ---------- FARM LOCATIONS TABLE ----------
        String createFarmLocations =
                "CREATE TABLE " + TABLE_FARM_LOCATIONS + " (" +
                        COL_LOCATION_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COL_LOCATION_NAME + " TEXT, " +
                        COL_LOCATION_DESCRIPTION + " TEXT, " +
                        COL_LOCATION_LATITUDE + " REAL, " +
                        COL_LOCATION_LONGITUDE + " REAL)";

        db.execSQL(createFarmLocations);

        // ---------- AUTO CREATE ADMIN USER ----------
        ContentValues admin = new ContentValues();
        admin.put(COL_EMAIL, "admin@agrilink.com");
        admin.put(COL_PASSWORD, "admin123");
        admin.put(COL_ROLE, "Admin");

        db.insert(TABLE_USERS, null, admin);
    }

    // ================= UPGRADE DB =================
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_POSTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CROP_TIPS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FARM_LOCATIONS);

        onCreate(db);
    }

    // ================= USER FUNCTIONS =================

    public boolean registerUser(String email, String password, String role) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COL_EMAIL, email);
        cv.put(COL_PASSWORD, password);
        cv.put(COL_ROLE, role);

        return db.insert(TABLE_USERS, null, cv) != -1;
    }

    public boolean checkLogin(String email, String password) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM users WHERE email=? AND password=?",
                new String[]{email, password}
        );

        boolean exists = cursor.getCount() > 0;
        cursor.close();

        return exists;
    }

    public int getUserId(String email) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT id FROM users WHERE email=?",
                new String[]{email}
        );

        if (cursor.moveToFirst()) {
            int id = cursor.getInt(0);
            cursor.close();
            return id;
        }

        cursor.close();
        return -1;
    }

    public String getUserRole(String email) {

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT role FROM users WHERE email=?",
                new String[]{email}
        );

        if (cursor.moveToFirst()) {
            String role = cursor.getString(0);
            cursor.close();
            return role;
        }

        cursor.close();
        return "";
    }

    // ================= ADMIN USERS =================

    public Cursor getAllUsers() {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT id, email, role FROM users",
                null
        );
    }

    public boolean deleteUser(int id) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_USERS,
                COL_USER_ID + "=?",
                new String[]{String.valueOf(id)}
        );

        return result > 0;
    }

    // ================= POSTS =================

    public long insertPost(
            int userId,
            String name,
            int qty,
            double price,
            String address,
            String phone,
            double lat,
            double lng,
            String image,
            String status) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COL_USER_ID_FK, userId);
        cv.put(COL_PRODUCT_NAME, name);
        cv.put(COL_QUANTITY, qty);
        cv.put(COL_PRICE, price);
        cv.put(COL_ADDRESS, address);
        cv.put(COL_PHONE, phone);
        cv.put(COL_LATITUDE, lat);
        cv.put(COL_LONGITUDE, lng);
        cv.put(COL_IMAGE, image);
        cv.put(COL_STATUS, status);

        return db.insert(TABLE_POSTS, null, cv);
    }

    public Cursor getAllPosts() {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM posts WHERE status='PUBLISHED'",
                null
        );
    }

    public Cursor getUserPosts(int userId) {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT id AS _id, * FROM posts WHERE user_id=?",
                new String[]{String.valueOf(userId)}
        );
    }

    public boolean updatePostStatus(int postId, String status) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put(COL_STATUS, status);

        int result = db.update(
                TABLE_POSTS,
                cv,
                COL_POST_ID + "=?",
                new String[]{String.valueOf(postId)}
        );

        return result > 0;
    }

    public boolean deletePost(int postId) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_POSTS,
                COL_POST_ID + "=?",
                new String[]{String.valueOf(postId)}
        );

        return result > 0;
    }

    // ================= CROP TIPS =================

    public long insertCropTip(String title, String description) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COL_TIP_TITLE, title);
        cv.put(COL_TIP_DESCRIPTION, description);

        return db.insert(TABLE_CROP_TIPS, null, cv);
    }

    public Cursor getAllCropTips() {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM " + TABLE_CROP_TIPS,
                null
        );
    }

    public boolean deleteCropTip(int id) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_CROP_TIPS,
                COL_TIP_ID + "=?",
                new String[]{String.valueOf(id)}
        );

        return result > 0;
    }

    // ================= FARM LOCATIONS =================

    public long insertFarmLocation(
            String name,
            String description,
            double latitude,
            double longitude) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();

        cv.put(COL_LOCATION_NAME, name);
        cv.put(COL_LOCATION_DESCRIPTION, description);
        cv.put(COL_LOCATION_LATITUDE, latitude);
        cv.put(COL_LOCATION_LONGITUDE, longitude);

        return db.insert(TABLE_FARM_LOCATIONS, null, cv);
    }

    public Cursor getAllFarmLocations() {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM " + TABLE_FARM_LOCATIONS +
                        " ORDER BY " + COL_LOCATION_ID + " DESC",
                null
        );
    }

    public boolean deleteFarmLocation(int locationId) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_FARM_LOCATIONS,
                COL_LOCATION_ID + "=?",
                new String[]{String.valueOf(locationId)}
        );

        return result > 0;
    }

    public Cursor getFarmLocationById(int id) {

        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM " + TABLE_FARM_LOCATIONS +
                        " WHERE " + COL_LOCATION_ID + "=?",
                new String[]{String.valueOf(id)}
        );
    }
}