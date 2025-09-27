package com.example.anew.finland;

/**
 * Class PopulationData
 */
public class PopulationData {

    private int year;
    private int population;

  //
  // Fields
  //

  
  //
  // Constructors
  //
  public PopulationData (int year,int population) {
      this.year = year;
      this.population = population;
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


    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int population) {
        this.population = population;
    }
}
