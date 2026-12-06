package com.example.lab_nt118.phan3;

public class Student {

    private int id;
    private String name;
    private String mssv;
    private String lop;
    private int avatarResId;

    public Student() {
    }

    public Student(int id, String name, String mssv, String lop, int avatarResId) {
        this.id = id;
        this.name = name;
        this.mssv = mssv;
        this.lop = lop;
        this.avatarResId = avatarResId;
    }

    public Student(String name, String mssv, String lop, int avatarResId) {
        this.name = name;
        this.mssv = mssv;
        this.lop = lop;
        this.avatarResId = avatarResId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMssv() {
        return mssv;
    }

    public void setMssv(String mssv) {
        this.mssv = mssv;
    }

    public String getLop() {
        return lop;
    }

    public void setLop(String lop) {
        this.lop = lop;
    }

    public int getAvatarResId() {
        return avatarResId;
    }

    public void setAvatarResId(int avatarResId) {
        this.avatarResId = avatarResId;
    }
}
