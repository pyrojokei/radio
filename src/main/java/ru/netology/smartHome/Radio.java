package ru.netology.smartHome;
public class Radio {

    public int currentNumberStation;
    public int currentVolume;

    public int getCurrentNumberStation() {
        return currentNumberStation;
    }

    public int getCurrentVolume() {
        return currentVolume;
    }

    public void setCurrentNumberStation(int newCurrentNumberStation) {
        if (newCurrentNumberStation < 0) {
            newCurrentNumberStation = 9;
            currentNumberStation = newCurrentNumberStation;
            return;
        }
        if (newCurrentNumberStation > 9) {
            return;
        }
        currentNumberStation = newCurrentNumberStation;
    }

    public void setCurrentVolume(int newCurrentVolume) {
        if (newCurrentVolume < 0) {
            return;
        }
        if (newCurrentVolume > 100) {
            return;
        }
        currentVolume = newCurrentVolume;
    }

    //public void setToMaxVolume(){
     //   currentVolume = 100;
  //  }

  //  public void setToMaxNumberStation(){
    //    currentNumberStation = 10;
    //}

   // public void setToMinNumberStation(){
    //    currentNumberStation = 0;
    //}


    public void switchNextFrequency() {
        if (currentNumberStation < 9) {
            currentNumberStation = currentNumberStation + 1;
        }
    }

    public void switchPreviousFrequency() {
        if (currentNumberStation < 9) {
            currentNumberStation = currentNumberStation - 1;
        }
    }

    public void increaseVolume() {
        if (currentVolume < 100) {
            currentVolume = currentVolume + 1;
        }
    }

    public void decreaseVolume() {
        if (currentVolume < 100) {
            currentVolume = currentVolume - 1;
        }
    }
}
