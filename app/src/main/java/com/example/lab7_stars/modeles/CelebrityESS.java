package com.example.lab7_stars.modeles;

public class CelebrityESS {
    private int celebrityIdESS;
    private String celebrityFullNameESS;
    private int celebrityImageESS;
    private float celebrityScoreESS;
    private static int autoIncrementESS = 0;

    public CelebrityESS(String celebrityFullNameESS, int celebrityImageESS, float celebrityScoreESS) {
        this.celebrityIdESS = ++autoIncrementESS;
        this.celebrityFullNameESS = celebrityFullNameESS;
        this.celebrityImageESS = celebrityImageESS;
        this.celebrityScoreESS = celebrityScoreESS;
    }

    public int getCelebrityIdESS() {
        return celebrityIdESS;
    }

    public String getCelebrityFullNameESS() {
        return celebrityFullNameESS;
    }

    public int getCelebrityImageESS() {
        return celebrityImageESS;
    }

    public float getCelebrityScoreESS() {
        return celebrityScoreESS;
    }

    public void setCelebrityFullNameESS(String celebrityFullNameESS) {
        this.celebrityFullNameESS = celebrityFullNameESS;
    }

    public void setCelebrityImageESS(int celebrityImageESS) {
        this.celebrityImageESS = celebrityImageESS;
    }

    public void setCelebrityScoreESS(float celebrityScoreESS) {
        this.celebrityScoreESS = celebrityScoreESS;
    }
}