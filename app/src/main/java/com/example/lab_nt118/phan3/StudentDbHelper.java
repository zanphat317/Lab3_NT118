package com.example.lab_nt118.phan3;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class StudentDbHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "students_card.db";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLE_STUDENTS = "students";
    public static final String COL_ID = "id";
    public static final String COL_NAME = "name";
    public static final String COL_MSSV = "mssv";
    public static final String COL_LOP = "lop";
    public static final String COL_AVATAR_RES_ID = "avatar_res_id";

    public StudentDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_STUDENTS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NAME + " TEXT NOT NULL, "
                + COL_MSSV + " TEXT NOT NULL UNIQUE, "
                + COL_LOP + " TEXT NOT NULL, "
                + COL_AVATAR_RES_ID + " INTEGER NOT NULL)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_STUDENTS);
        onCreate(db);
    }

    public long insertStudent(Student student) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NAME, student.getName());
        values.put(COL_MSSV, student.getMssv());
        values.put(COL_LOP, student.getLop());
        values.put(COL_AVATAR_RES_ID, student.getAvatarResId());

        long id = db.insert(TABLE_STUDENTS, null, values);
        db.close();
        return id;
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(
                TABLE_STUDENTS,
                new String[]{COL_ID, COL_NAME, COL_MSSV, COL_LOP, COL_AVATAR_RES_ID},
                null, null, null, null,
                COL_ID + " ASC"
        );

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int idxId = cursor.getColumnIndexOrThrow(COL_ID);
                int idxName = cursor.getColumnIndexOrThrow(COL_NAME);
                int idxMssv = cursor.getColumnIndexOrThrow(COL_MSSV);
                int idxLop = cursor.getColumnIndexOrThrow(COL_LOP);
                int idxAvatar = cursor.getColumnIndexOrThrow(COL_AVATAR_RES_ID);

                do {
                    students.add(new Student(
                            cursor.getInt(idxId),
                            cursor.getString(idxName),
                            cursor.getString(idxMssv),
                            cursor.getString(idxLop),
                            cursor.getInt(idxAvatar)
                    ));
                } while (cursor.moveToNext());
            }
            cursor.close();
        }
        db.close();
        return students;
    }

    public int updateStudent(Student student) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NAME, student.getName());
        values.put(COL_MSSV, student.getMssv());
        values.put(COL_LOP, student.getLop());
        values.put(COL_AVATAR_RES_ID, student.getAvatarResId());

        int rows = db.update(
                TABLE_STUDENTS,
                values,
                COL_ID + " = ?",
                new String[]{String.valueOf(student.getId())}
        );
        db.close();
        return rows;
    }

    public int deleteStudent(int id) {
        SQLiteDatabase db = getWritableDatabase();
        int rows = db.delete(
                TABLE_STUDENTS,
                COL_ID + " = ?",
                new String[]{String.valueOf(id)}
        );
        db.close();
        return rows;
    }

    public boolean isMssvExists(String mssv) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(
                TABLE_STUDENTS,
                new String[]{COL_ID},
                COL_MSSV + " = ?",
                new String[]{mssv},
                null, null, null
        );
        boolean exists = false;
        if (cursor != null) {
            exists = cursor.moveToFirst();
            cursor.close();
        }
        db.close();
        return exists;
    }

    public int getStudentsCount() {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_STUDENTS, null);
        int count = 0;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
            cursor.close();
        }
        db.close();
        return count;
    }
}
