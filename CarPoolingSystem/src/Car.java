public class Car {
    private String code = "";
    private Route route;
    private static int passCapacity; // maximum passenger capacity for the car.

    public Car(){

    }
    public Car(String code, Route route, int passCapacity){
        this.code = code;
        this.route = route;
        this.passCapacity = passCapacity;
    }

    public String getCode(){
        return code;
    }

    public Route getRoute(){
        return route;
    }

    public int getPassCapacity(){
        return passCapacity;
    }

    public void setCode(String code){
        this.code = code;
    }

    public void setRoute(Route route){
        this.route = route;
    }

    public void setPassCapacity(int passCapacity){
        this.passCapacity = passCapacity;
    }

    @Override
    public String toString(){
        return "code: "+code+", passenger capacity: "+passCapacity+", route: \n"+route;
    }

}
