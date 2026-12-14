public class Route {
    private String pickupAddress;
    private String destinationAddress;
    private double tripPrice;

    public Route(){

    }
    public Route(String pickupAddress, String destinationAddress, double tripPrice){
        this.pickupAddress = pickupAddress;
        this.destinationAddress = destinationAddress;
        this.tripPrice = tripPrice;
    }

    public String getPickupAddress(){
        return pickupAddress;
    }
    public String getDestinationAddress(){
        return destinationAddress;
    }
    public double getTripPrice(){
        return tripPrice;
    }

    public void setPickupAddress(String pickupAddress){
        this.pickupAddress = pickupAddress;
    }
    public void setDestinationAddress(String destinationAddress){
        this.destinationAddress = destinationAddress;
    }
    public void setTripPrice(double tripPrice){
        this.tripPrice = tripPrice;
    }

    @Override
    public String toString(){
        return "Pickup address: "+pickupAddress+", destination address: "+destinationAddress;
    }
}
