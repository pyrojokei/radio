package ru.netology.smartHome;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RadioTest {

    @Test
    public void shouldSetNumberStation() {
        Radio radio = new Radio();

        radio.setCurrentNumberStation(4);

        int expected = 4;
        int actual = radio.getCurrentNumberStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetMaxNumberStation() {
        Radio radio = new Radio();

        radio.setCurrentNumberStation(9);

        int expected = 9;
        int actual = radio.getCurrentNumberStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSetMinNumberStation() {
        Radio radio = new Radio();

        radio.setCurrentNumberStation(0);

        int expected = 0;
        int actual = radio.getCurrentNumberStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldNotSetUnderMinNumberStation() {
        Radio radio = new Radio();

        radio.setCurrentNumberStation(-1);

        int expected = 9;
        int actual = radio.getCurrentNumberStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldNotSetNumberStationAboveMax() {
        Radio radio = new Radio();

        radio.setCurrentNumberStation(10);

        int expected = 0;
        int actual = radio.getCurrentNumberStation();

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSwitchNextNumberStation() {
        Radio radio = new Radio();

        radio.setCurrentNumberStation(2);
        radio.switchNextFrequency();

        int expected = 3;
        int actual = radio.getCurrentNumberStation();
        System.out.println(radio.currentNumberStation);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldSwitchPrevNumberStation() {
        Radio radio = new Radio();

        radio.setCurrentNumberStation(2);
        radio.switchPreviousFrequency();

        int expected = 1;
        int actual = radio.getCurrentNumberStation();
        System.out.println("prev: " + radio.currentNumberStation);

        Assertions.assertEquals(expected, actual);
    }


    @Test
    public void shouldSetToMaxVolume() {
        Radio radio = new Radio();

        radio.setCurrentVolume(100);

        int expected = 100;
        int actual = radio.getCurrentVolume();

        Assertions.assertEquals(expected, actual);
    }
}
