class Automobile {
    public void drive() {
        System.out.println("Automobile is Driving");
    }

    public void fly() {
        System.out.println("Automobile not capable of Flying");
    }

    public void fuelType() {
        System.out.println("Automobile run on petrol >>");
    }
}

class PetrolCar extends Automobile {
} // uses all defaults

class ElectricCar extends Automobile {
    @Override
    public void fuelType() {
        System.out.println("Automobile fuel is charging >>");
    }
}

class Airplane extends Automobile {
    @Override
    public void drive() {
        System.out.println("Automobile is not Driving");
    } // duplicated

    @Override
    public void fly() {
        System.out.println("Automobile capable Fly With wings");
    }
}

class Helicopter extends Automobile {
    @Override
    public void drive() {
        System.out.println("Automobile is not Driving");
    } // duplicated

    @Override
    public void fly() {
        System.out.println("Automobile capable Fly with fan at head");
    }
}

class ElectricDrone extends Automobile {
    @Override
    public void drive() {
        System.out.println("Automobile is not Driving");
    } // duplicated

    @Override
    public void fly() {
        System.out.println("Automobile capable Fly with fan at head");
    } // duplicated

    @Override
    public void fuelType() {
        System.out.println("Automobile fuel is charging >>");
    } // duplicated
}

class FlyingElectricCar extends ElectricCar {
    @Override
    public void fly() {
        System.out.println("Automobile capable Fly With wings");
    } // duplicated
}

public class Automobile_inheritance_bad_here {
    public static void main(String[] args) {
        Automobile car = new ElectricCar();
        car.drive();
        car.fly();
        car.fuelType();

        Automobile drone = new ElectricDrone();
        drone.fly();
    }
}