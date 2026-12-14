abstract class Passenger {
    private String name;
    private String ID;
    protected Car reservedCar;
    protected double tripCost;
    protected boolean carIsReserved = false;

    public Passenger(){

    }
    public Passenger(String name, String ID){
        this.name = name;
        this.ID = ID;
    }

    public Car getReservedCar(){
        return reservedCar;
    }
    public double getTripCost(){
        return tripCost;
    }
    public String getName(){
        return name;
    }

    public void setReservedCar(Car car){
        this.reservedCar = car;
    }
    public void setTripCost(double tripCost){
        this.tripCost = tripCost;
    }
    public void setName(String name){
        this.name = name;
    }

    protected void invalidPassengerCapacity(int x) throws Exception{
        if (x <= 0){
            throw new Exception("Invalid Passenger Capacity. The passenger capacity must be 1 or larger.");
        }
    }

    abstract void reserveCar(Car car, int passNum) throws Exception;

    public void tripDisplay(){
        System.out.println("No trip has been assigned yet.");
    }

    @Override
    public String toString(){
        return "Name: "+name+", ID: "+ID+", trip price: "+tripCost+", reserved car: \n"+reservedCar;
    }




}
