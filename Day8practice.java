public  class  Day8practice{
    static class Vehicle{
        String brand;
        int speed;
        String color;

         Vehicle(String brand, int speed, String color) {
            this.brand = brand;
            this.speed = speed;
            this.color = color;
        }

        void move(){
            System.out.println( brand + " is moving ");
        }
        void stop(){
            System.out.println(brand + " stopped ");
        }
        void display(){
            System.out.println("BRAND : " + brand);
            System.out.println("SPEED : " + speed);
            System.out.println("COLOR : " + color);
            System.out.println("-----------------");
        }
        

    }

    static class Car extends Vehicle{

        int numDoors;

         Car(String brand, int speed, String color,int numDoors) {
            super(brand, speed, color);
            this.numDoors = numDoors;
        }

        void honk(){
            System.out.println(brand + " beeps..! ");
        }
        void display(){
            super.display();
            System.out.println("DOORS : " + numDoors);
            System.out.println("--------");
        }
        
    }

   static  class  Bike extends Vehicle{

        boolean hasGear;

        Bike(String brand,int speed, String color,boolean hasGear){
            super( brand,speed,color);
            this. hasGear = hasGear;
        }
        void Wheelie(){
            System.out.println( brand + " does wheelie! ");
        }

        void display(){
            super.display();
        }
    }

    public static void main(String[] args) {
        Car c1 = new Car("VW",150,"BLACK",4);
        Car c2 = new Car("TOYATA",140,"WHITE",5);
        Bike B1 = new Bike("YAMAHA",130,"BROWN",true);
        Bike B2 = new Bike("ROYAL ENFIELD",160,"BLACK",true);

        System.out.println("-----CAR DETAILS-----");
        c1.display();
        c2.display();
        B1.display();
        B2.display();
        System.out.println("----DRIVING-----");
        c1.move();
        c1.stop();
        c2.move();
        c2.stop();
        B1.move();
        B1.stop();
        B2.move();
        B2.stop();

        c1.honk();
        c2.honk();

        B1.Wheelie();
        B2.Wheelie(); 
    }

}