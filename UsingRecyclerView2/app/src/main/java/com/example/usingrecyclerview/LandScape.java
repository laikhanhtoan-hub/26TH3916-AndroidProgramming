package com.example.usingrecyclerview;

public class LandScape {

    String LandImageFileName;
    String LandCation;

    public LandScape(String landCation, String landImageFileName) {
        LandCation = landCation;
        LandImageFileName = landImageFileName;
    }

    public String getLandImageFileName() {
        return LandImageFileName;
    }

    public void setLandImageFileName(String landImageFileName) {
        LandImageFileName = landImageFileName;
    }

    public String getLandCation() {
        return LandCation;
    }

    public void setLandCation(String landCation) {
        LandCation = landCation;
    }
}
