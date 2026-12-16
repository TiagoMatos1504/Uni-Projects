public class Route {
    //Atributos
    public City cityOrigin;
    public City cityDestination;
    public double distance;
    //Construtor
    public Route(City cityOrigin, City cityDestination, double distance){
        this.cityOrigin=cityOrigin;
        this.cityDestination=cityDestination;
        if(distance < 100){
            this.distance = 100;
        }
        else{
            this.distance=distance;
        }
    }
    //getters
    public City getCityOrigin(){
        return cityOrigin;
    }
    public City getCityDestination(){
        return cityDestination;
    }
    public double getDistance(){
        return distance;
    }
    //métodos
    public String toString(){
        return "City of Origin: " + cityOrigin + ", City of Destination: " + cityDestination + ", Distance: " + distance;
    }
    public boolean equals(Object object) {
        Route other = (Route) object;

        if (cityOrigin.equals(other.cityOrigin) && cityDestination.equals(other.cityDestination)) {
            return true;
        }
        if (cityOrigin.equals(other.cityDestination) && cityDestination.equals(other.cityOrigin)) {
            return true;
        }
        return false;
    }
    public int hashCode() {
        return getCityOrigin().hashCode() + getCityDestination().hashCode();
    }
}
