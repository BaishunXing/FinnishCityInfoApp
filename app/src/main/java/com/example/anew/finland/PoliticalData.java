package com.example.anew.finland;

/**
 * Class PoliticalData
 */
public class PoliticalData {

  //
  // Fields
  //
  private int year;
  private double employment_rate;
  private double workplace_self_sufficiency;
  
  //
  // Constructors
  //
  public PoliticalData (int year, double employment_rate,double workplace_self_sufficiency) {

      this.year = year;
      this.employment_rate = employment_rate;
      this.workplace_self_sufficiency = workplace_self_sufficiency;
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

    public double getEmployment_rate() {
        return employment_rate;
    }

    public void setEmployment_rate(double employment_rate) {
        this.employment_rate = employment_rate;
    }

    public double getWorkplace_self_sufficiency() {
        return workplace_self_sufficiency;
    }

    public void setWorkplace_self_sufficiency(double workplace_self_sufficiency) {
        this.workplace_self_sufficiency = workplace_self_sufficiency;
    }
}
