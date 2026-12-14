public class Subscribe_Passenger extends Passenger{

    public Subscribe_Passenger(){

    }
    public Subscribe_Passenger(String name, String ID, Car car){
        super(name, ID);
        reserveCar(car);
    }

    public void reserveCar(Car car){
        try {
            invalidPassengerCapacity(car.getPassCapacity());
            tripCost = car.getRoute().getTripPrice()*0.5;
            reservedCar = car;
            reservedCar.setPassCapacity(car.getPassCapacity()-1);
            carIsReserved = true;
        } catch (Exception e) {
            System.out.println(e.getMessage()+" \n"+car.toString());
        }
    }

    @Override
    public void tripDisplay(){
        System.out.println("Passenger name: " + super.getName());
        if (carIsReserved) {
            System.out.println(
                    "Car reserved: " + reservedCar.getCode() +
                    "\nDestination: " + reservedCar.getRoute().getDestinationAddress() +
                    "\nTrip cost: $" + tripCost + " (A 50% subscription discount applied.)");
        }
        else {
            super.tripDisplay();
        }
    }
}
