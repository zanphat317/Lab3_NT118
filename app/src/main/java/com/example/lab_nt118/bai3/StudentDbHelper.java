package com.example.lab_nt118.bai3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class StudentDbHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "student_manager.db";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLE_SINHVIEN = "sinhvien";
    public static final String COL_MSSV = "mssv";
    public static final String COL_HOTEN = "hoten";
    public static final String COL_LOP = "lop";

    public StudentDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_SINHVIEN + " ("
                + COL_MSSV + " TEXT PRIMARY KEY, "
                + COL_HOTEN + " TEXT, "
                + COL_LOP + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SINHVIEN);
        onCreate(db);
    }

    public long insert(SinhVien sv) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_MSSV, sv.getMssv());
        values.put(COL_HOTEN, sv.getHoTen());
        values.put(COL_LOP, sv.getLop());
        long result = db.insert(TABLE_SINHVIEN, null, values);
        db.close();
        return result;
    }

    public int update(SinhVien sv) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_HOTEN, sv.getHoTen());
        values.put(COL_LOP, sv.getLop());
        int rowsAffected = db.update(
                TABLE_SINHVIEN,
                values,
                COL_MSSV + " = ?",
                new String[]{sv.getMssv()}
        );
        db.close();
        return rowsAffected;
    }

    public int delete(String mssv) {
        SQLiteDatabase db = getWritableDatabase();
        int rowsDeleted = db.delete(
                TABLE_SINHVIEN,
                COL_MSSV + " = ?",
                new String[]{mssv}
        );
        db.close();
        return rowsDeleted;
    }

    public SinhVien getByMssv(String mssv) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(
                TABLE_SINHVIEN,
                new String[]{COL_MSSV, COL_HOTEN, COL_LOP},
                COL_MSSV + " = ?",
                new String[]{mssv},
                null,
                null,
                null
        );

        SinhVien sv = null;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                sv = new SinhVien(
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_MSSV)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_HOTEN)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_LOP))
                );
            }
            cursor.close();
        }
        db.close();
        return sv;
    }

    public List<SinhVien> getAll() {
        List<SinhVien> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_SINHVIEN, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int idxMssv = cursor.getColumnIndexOrThrow(COL_MSSV);
                int idxHoTen = cursor.getColumnIndexOrThrow(COL_HOTEN);
                int idxLop = cursor.getColumnIndexOrThrow(COL_LOP);
                do {
                    list.add(new SinhVien(
                            cursor.getString(idxMssv),
                            cursor.getString(idxHoTen),
                            cursor.getString(idxLop)
                    ));
                } while (cursor.moveToNext());
            }
            cursor.close();
        }
        db.close();
        return list;
    }
}
