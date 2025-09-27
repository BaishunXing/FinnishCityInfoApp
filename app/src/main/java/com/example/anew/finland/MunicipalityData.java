package com.example.anew.finland;


/**
 * Class MunicipalityData
 */
public class MunicipalityData {

  //
  // Fields
  //

  private PoliticalData new_attribute;
  private WeatherData new_attribute_1;
  private PopulationData new_attribute_2;
  private String registered_company_num;
  private String valid_licence_num;
  
  //
  // Constructors
  //
  public MunicipalityData (PoliticalData politicalData,PopulationData populationData, WeatherData weatherData) {
      this.new_attribute  = politicalData;
      this.new_attribute_1 = weatherData;
      this.new_attribute_2 = populationData;
  };

    public MunicipalityData(PoliticalData new_attribute, PopulationData new_attribute_2, String registered_company_num, String valid_licence_num) {
        this.new_attribute = new_attribute;
        this.new_attribute_2 = new_attribute_2;
        this.registered_company_num = registered_company_num;
        this.valid_licence_num = valid_licence_num;
    }

    public MunicipalityData(PoliticalData new_attribute, PopulationData new_attribute_2, WeatherData new_attribute_1, String registered_company_num, String valid_licence_num) {
        this.new_attribute = new_attribute;
        this.new_attribute_1 = new_attribute_1;
        this.new_attribute_2 = new_attribute_2;
        this.registered_company_num = registered_company_num;
        this.valid_licence_num = valid_licence_num;
    }
    //
  // Methods
  //


  //
  // Accessor methods
  //

  /**
   * Set the value of new_attribute
   * @param newVar the new value of new_attribute
   */
  public void setNew_attribute (PoliticalData newVar) {
    new_attribute = newVar;
  }

  /**
   * Get the value of new_attribute
   * @return the value of new_attribute
   */
  public PoliticalData getNew_attribute () {
    return new_attribute;
  }

  /**
   * Set the value of new_attribute_1
   * @param newVar the new value of new_attribute_1
   */
  public void setNew_attribute_1 (WeatherData newVar) {
    new_attribute_1 = newVar;
  }

  /**
   * Get the value of new_attribute_1
   * @return the value of new_attribute_1
   */
  public WeatherData getNew_attribute_1 () {
    return new_attribute_1;
  }

  /**
   * Set the value of new_attribute_2
   * @param newVar the new value of new_attribute_2
   */
  public void setNew_attribute_2 (PopulationData newVar) {
    new_attribute_2 = newVar;
  }

  /**
   * Get the value of new_attribute_2
   * @return the value of new_attribute_2
   */
  public PopulationData getNew_attribute_2 () {
    return new_attribute_2;
  }

  //
  // Other methods
  //


    public String getRegistered_company_num() {
        return registered_company_num;
    }

    public void setRegistered_company_num(String registered_company_num) {
        this.registered_company_num = registered_company_num;
    }

    public String getValid_licence_num() {
        return valid_licence_num;
    }

    public void setValid_licence_num(String valid_licence_num) {
        this.valid_licence_num = valid_licence_num;
    }
}
