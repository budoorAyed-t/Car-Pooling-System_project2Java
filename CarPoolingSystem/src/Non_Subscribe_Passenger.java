public class Non_Subscribe_Passenger extends Passenger{
    private boolean discountCoupon;

    public Non_Subscribe_Passenger(){

    }
    public Non_Subscribe_Passenger(String name, String ID, Car car, int passNum, boolean discountCoupon){
        super(name, ID);
        this.discountCoupon = discountCoupon;
        reserveCar(car, passNum);
    }

    public void reserveCar(Car car, int passNum){
        try {
            invalidPassengerCapacity(car.getPassCapacity());
            if (passNum <= car.getPassCapacity()){
                reservedCar = car;
                reservedCar.setPassCapacity(car.getPassCapacity()-passNum);
                carIsReserved = true;
                if (discountCoupon) {
                    tripCost = car.getRoute().getTripPrice() - (car.getRoute().getTripPrice() * 0.1);
                }
                else {
                    tripCost = car.getRoute().getTripPrice();
                }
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
        System.out.println("Passenger name: " + super.getName());
        if (carIsReserved) {
            System.out.println(
                    "Car reserved: " + reservedCar.getCode() +
                    "\nDestination: " + reservedCar.getRoute().getDestinationAddress());
            if (discountCoupon) {
                System.out.println("Trip cost: $" + tripCost + " (A 10% coupon discount applied.)");
            } else {
                System.out.println("Trip cost: $" + tripCost);
            }
        }
        else {
            super.tripDisplay();
        }
    }
}
