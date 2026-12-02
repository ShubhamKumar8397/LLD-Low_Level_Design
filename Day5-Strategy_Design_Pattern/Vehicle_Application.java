


interface Drive{
    void drive();
}


class Driving implements Drive{
    @Override 
    public void drive(){
        System.out.println("Vehicle is Driving");
    }
}

class nonDriving implements Drive{
    @Override 
    public void drive(){
        System.out.println("Vehicle is not Driving");
    }
}

interface Flying{
    void fly();
}

class FlyingWithWings implements  Flying{
    @Override
    public void fly(){
        System.out.println("Vehicle capable Fly With wings");
    }
}

class FlyingWithFan implements Flying{
    @Override 
    public void fly(){
        System.out.println("vehicle capable Fly with fan at head");
    }
}

class nonFlying implements Flying{
    @Override 
    public void fly(){
        System.out.println("Vehicle not capable of Flying");
    }
}

interface Fueling{
    void fuelType();
}

class charging implements Fueling{
    @Override 
    public void fuelType(){
        System.out.println("Vehicle fuel is charging >>");
    }
}

class petrol implements Fueling{
    @Override 
    public void fuelType(){
        System.out.println("Vehicle run on petrol >> ");
    }
}

class Vehicle{
    private Drive isDriving;
    private Flying isFlying;
    private Fueling whichFueling;

    public Vehicle(Drive isDriving, Flying isFlying, Fueling whichFueling){
        this.isDriving = isDriving;
        this.isFlying = isFlying;
        this.whichFueling = whichFueling;
    }

    public void drive(){
        isDriving.drive();
    }

    public void fly(){
        isFlying.fly();
    }

    public void fuelType(){
        whichFueling.fuelType();
    }
}

public class Vehicle_Application {
    public static void main(String [] args){

        // we build a charging car;

        Drive isDriving = new Driving();
        Fueling whichFueling = new charging();
        Flying isFlying = new nonFlying();
        
        Vehicle chargingCar = new Vehicle(isDriving, isFlying, whichFueling);
        chargingCar.drive();
        chargingCar.fly();
        chargingCar.fuelType();
    }
}
