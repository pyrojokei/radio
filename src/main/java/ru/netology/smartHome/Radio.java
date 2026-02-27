package ru.netology.smartHome;

public class Radio {
    private int stationsCount = 10;
    private int currentNumberStation;
    private int currentVolume;

    public Radio() {
    }

    public Radio(int stationsCount) {
        this.stationsCount = stationsCount;
    }

    public int getCurrentNumberStation() {
        return currentNumberStation;
    }

    public void setCurrentNumberStation(int newCurrentNumberStation) {
        if (newCurrentNumberStation < 0) {
            return;
        }
        if (newCurrentNumberStation > stationsCount - 1) {
            return;
        }
        currentNumberStation = newCurrentNumberStation;
    }

    public int getCurrentVolume() {
        return currentVolume;
    }

    public void setCurrentVolume(int newCurrentVolume) {
        if (newCurrentVolume < 0) {
            return;
        }
        if (newCurrentVolume > 100) {
            currentVolume = 100;
            return;
        }
        currentVolume = newCurrentVolume;
    }

    public void next() {
        if (currentNumberStation == stationsCount - 1) {
            currentNumberStation = 0;
        } else {
            currentNumberStation++;
        }
    }

    public void prev() {
        if (currentNumberStation == 0) {
            currentNumberStation = stationsCount - 1;
        } else {
            currentNumberStation--;
        }
    }

    public void increaseVolume() {
        if (currentVolume < 100) {
            currentVolume++;
        }
    }

    public void decreaseVolume() {
        if (currentVolume > 0) {
            currentVolume--;
        }
    }
}
