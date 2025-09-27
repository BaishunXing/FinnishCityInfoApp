package com.example.anew.finland;

/**
 * Class WeatherData
 */
public class WeatherData {

  //
  // Fields
  //
  private double temp;
  private double speed;
  private String weather;
  //
  // Constructors
  //
  public WeatherData (double temp,double speed, String weather) {
      this.temp = temp;
      this.speed = speed;
      this.weather = weather;
  };
  
  //
  // Methods
  //


  //
  // Accessor methods
  //

  //
  // Other methods
  //


    public double getTemp() {
        return temp;
    }

    public void setTemp(double temp) {
        this.temp = temp;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }
}
