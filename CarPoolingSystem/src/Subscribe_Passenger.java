public class Subscribe_Passenger extends Passenger{

    public Subscribe_Passenger(){

    }
    public Subscribe_Passenger(String name, String ID, Car car, int passNum){
        super(name, ID);
        reserveCar(car, passNum);
    }

    public void reserveCar(Car car, int passNum){
        try {
            invalidPassengerCapacity(car.getPassCapacity());
            tripCost = car.getRoute().getTripPrice()*0.5;
            if (passNum <= car.getPassCapacity()){
                reservedCar = car;
            }
            else{
                System.out.println("The number of passengers exceeded the vehicle's capacity.");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public void tripDisplay(){
        System.out.println("Passenger name: "+super.getName()+
                ".\nCar reserved: "+reservedCar.getCode()+
                ".\nDestination: "+reservedCar.getRoute().getDestinationAddress()+
                ".\nTrip cost: $"+tripCost+" (A 50% subscription discount applied.)");
    }
}
