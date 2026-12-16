import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
public class AirLine {
    //Atributos
    private String name;
    private HashMap<String, City> airports;
    private HashSet<Route> routes;
    //Construtor
    public AirLine(String name){
        this.name=name;
        this.airports = new HashMap<>();
        this.routes = new HashSet<>();
    }
    //Métodos
    public City searchAirport(String airportCode){
        return airports.get(airportCode);
    }
    public boolean addRoute(String originCode, String destinationCode, double distance){
        City cityOrigin = searchAirport(originCode);
        City cityDestination = searchAirport(destinationCode);
        if(cityOrigin == null || cityDestination == null){
            return false;
        }
        Route route = new Route(cityOrigin, cityDestination, distance);
        return routes.add(route);
    }
    public void showAllData(){
        Iterator<City> cityIterator = airports.values().iterator();
        while (cityIterator.hasNext()) {
            City city = cityIterator.next();
            System.out.println(city.getAirportCode() + city.getName());
        }
        Iterator<Route> routeIterator = routes.iterator();
        while (routeIterator.hasNext()) {
            Route route = routeIterator.next();
            System.out.println(route.getCityOrigin() + "<->" + route.getCityDestination() + "(" + route.getDistance() + " km)");
        }
    }
    
    public void mergeCompany(AirLine other) {
        airports.putAll(other.airports);
        routes.addAll(other.routes);
    }
    
    public void showStatistics() {
        System.out.println("Total de aeroportos: " + airports.size());
        System.out.println("Total de rotas: " + routes.size());

        if (routes.isEmpty()) {
            System.out.println("Sem rotas para calcular estatísticas.");
            return;
        }

        int totalDistance = 0;
        Route longest = null;
        Route shortest = null;

        for (Route route : routes) {
            totalDistance += route.getDistance();

            if (longest == null || route.getDistance() > longest.getDistance()) {
                longest = route;
            }
            if (shortest == null || route.getDistance() < shortest.getDistance()) {
                shortest = route;
            }
        }

        int average = totalDistance / routes.size();

        System.out.println("Distância média: " + average + " Km");
        System.out.println("Maior rota: " + longest.getCityOrigin() + "-" + longest.getCityDestination()
                + " (" + longest.getDistance() + " Km)");
        System.out.println("Menor rota: " + shortest.getCityOrigin() + "-" + shortest.getCityDestination()
                + " (" + shortest.getDistance() + " Km)");
    }
}
