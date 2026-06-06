public class Day11prac {
    static abstract class Vehicle {

        String brand;
        int speed;

        Vehicle(String brand, int speed) {
            this.brand = brand;
            this.speed = speed;
        }

        void display() {
            System.out.println("Brand : " + brand);
            System.out.println("Speed : " + speed);
        }

        abstract void fuelType();
        abstract double calculateMileage();
    }

    static class Car extends Vehicle {
        int numDoors;
        Car(String brand, int speed, int numDoors) {
            super(brand, speed);
            this.numDoors = numDoors;
        }

        @Override
        void fuelType() {
            System.out.println("Petrol is  fuel type of  " + brand);
        }

        @Override
        double calculateMileage() {
            return speed * 0.1;
        }

        @Override
        void display() {
            super.display();
            System.out.println("Doors : " + numDoors);
            System.out.println(" Mileage : " + calculateMileage());
            System.out.println("------------------------");
        }
    }

    interface Chargeable {
        void charge();
    }

    interface Serviceable {
        void service();
    }

    static class ElectricCar extends Vehicle
            implements Chargeable,Serviceable {

        int batteryCapacity;

        ElectricCar(String brand, int speed, int batteryCapacity) {
            super(brand, speed);
            this.batteryCapacity = batteryCapacity;
        }

        @Override
        void fuelType() {
            System.out.println("Electric battery is fuel type of " + brand);
        }

        @Override
        double calculateMileage() {
            return speed * 0.2;
        }

        @Override
        public void charge() {
            System.out.println(brand + " is charging...");
        }

        @Override
        public void service() {
            System.out.println(brand + " is under service...");
        }

        @Override
        void display() {
            super.display();
            System.out.println("Battery Capacity : " + batteryCapacity + " kWh");
            System.out.println("Mileage : " + calculateMileage());
            System.out.println("------------------------");
        }
    }

    public static void main(String[] args) {

        Car c1 = new Car("vw", 120, 4);

        c1.display();
        c1.fuelType();

        ElectricCar e1 = new ElectricCar("Tesla", 150, 80);

        e1.display();
        e1.fuelType();
        e1.charge();
        e1.service();
    }
}