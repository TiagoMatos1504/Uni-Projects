import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        ArrayList<AirLine> airlines = new ArrayList<AirLine>();
        Scanner scan = new Scanner(System.in);
        int opcao = 0;
        while (opcao != 99){ 
            System.out.println("***WELCOME TO AIRLINE ORGANIZER***");
            System.out.println("1 - Create Airline");
            System.out.println("2 - Create Airport");
            System.out.println("3 - Create Route");
            System.out.println("4 - Show Data");
            System.out.println("5 - Show Statistics");
            System.out.println("6 - Merge Airlines");
            System.out.println("99 - Exit");
            System.out.print("Select an Option -> ");
            opcao = scan.nextInt();
            if(opcao< 1 || opcao > 6 && opcao !=99){
                System.out.println("Try Again!");
            }
            switch(opcao){
                case 1:
                    System.out.print("Name of the Airline: ");
                    String name = scan.nextLine();
                    AirLine airline = new AirLine(name);
                    airlines.add(airline);
                    break;
                case 2:
                    System.out.print("Name of the City: ");
                    String nameCity = scan.nextLine();
                    System.out.print(""); //LineBreak
                    System.out.print("Airport code: ");
                    String code = scan.nextLine();
                    System.out.print(""); //LineBreak
                    System.out.print("Localization (EU; GLOBAL): ");
                    String localization = scan.nextLine();
                    if("EU".equals(localization)){
                        City city = new City(nameCity, code, City.Localization.EU);
                    }
                    else if("GLOBAL".equals(localization)){
                        City city = new City(nameCity, code, City.Localization.GLOBAL);
                    }
                    else{
                        System.out.print(""); //LineBreak
                        System.out.println("Invalid localization!");
                    }
                    break;
                case 3:
                    System.out.print("Code of the City of Origin: ");
                    String codeOrigin = scan.nextLine();
                    System.out.print(""); //LineBreak
                    System.out.print("code of the City of Destination: ");
                    String codeDestination = scan.nextLine();
                    System.out.print(""); //LineBreak
                    System.out.print("Distance: ");
                    double distance = scan.nextDouble();
                    if (airlines.isEmpty()) {
                        System.out.println("Create an airline before adding a route.");
                    } else {
                        airlines.get(0).addRoute(codeOrigin, codeDestination, distance);
                    }
                    break;
                case 4:
                    if (airlines.isEmpty()) {
                        System.out.println("Create an airline before showing data.");
                    } else {
                        airlines.get(0).showAllData();
                    }
                    break;
                case 5:
                    if (airlines.isEmpty()) {
                        System.out.println("Create an airline before showing data.");
                    } else {
                        airlines.get(0).showStatistics();
                    }
                case 6:
                    if (airlines.size() < 2) {
                        System.out.println("Create at least two airlines before merging.");
                    } else {
                        airlines.get(0).mergeCompany(airlines.get(1));
                    }
                    break;
                case 99:
                    System.out.println("Exiting...");
                    break;
            }
        }
    scan.close();}
}
