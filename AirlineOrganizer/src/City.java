public class City {
    //Enum Localization
    public enum Localization{
        EU, GLOBAL,
    }
    //Atributos
    private String name;
    private String airportCode;
    private Localization localization;
    //Construtor
    public City(String name, String airportCode, Localization localization){
        this.name=name;
        this.airportCode=airportCode;
        this.localization=localization;
    }
    //getters
    public String getName(){
        return name;
    }
    public Localization getLocalization(){
        return localization;
    }
    public String getAirportCode(){
        return airportCode;
    }
    //toString()
    public String toString(){
        return "Name: " + name + ", AirportCode: " + airportCode + ", Localization: " + localization;
    }
}
