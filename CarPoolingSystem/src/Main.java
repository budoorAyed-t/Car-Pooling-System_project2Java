//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Route MeccaRoute = new Route("Taif","Makkah Al-Mukarramahv", 700);
        Route JeddahRoute = new Route("Taif", "Jeddah", 500);

        Car MeccaTrip = new Car("RFD1095", MeccaRoute, 0);
        Car JeddahTrip = new Car("BHF6408", JeddahRoute, 5);

        Passenger[] passengers = new Passenger[2];
        passengers[0] = new Non_Subscribe_Passenger("Khalid", "1127462897", MeccaTrip, false);
        passengers[1] = new Subscribe_Passenger("Ahmed", "1112647382", JeddahTrip);

        System.out.println("\n\t\tPassengers Information: \n");
        passengers[0].tripDisplay();
        System.out.println(" ");
        passengers[1].tripDisplay();


    }
}