public class Day5practice{


    static  class Phone {

        String brand;
        String model;
        int price;
        boolean isAndroid;


         void display(){
            System.out.println(" BRAND : " + brand);
            System.out.println(" MODEL : " + model);
            System.out.println(" PRICE : " + price);
            System.out.println(" ISANDROID : " + isAndroid);
            System.out.println("-----------------------");
            }

        void checkPrice(){
            if(price > 20000){
                System.out.println("PREMIUM PHONE");
            }else{
                System.out.println("BUDGET PHONE");
            }
        }  
        
    }
    public static void main(String[] args) {

        Phone phone1 = new Phone();
        phone1.brand ="samsung";
        phone1.model ="S22";
        phone1.price =100000;
        phone1.isAndroid =true;

        Phone phone2 = new Phone();
        phone2.brand = "vivo";
        phone2.model = "Y22";
        phone2.price = 18000;
        phone2.isAndroid = true;


        Phone phone3 = new Phone();
        phone3.brand = "Iphone";
        phone3.model = "15pro";
        phone3.price = 52000;
        phone3.isAndroid = false;

        System.out.println("===PHONE DETAILS===");
        phone1.display();
        phone2.display();
        phone3.display();


        System.out.println("===CHECK PRICE===");
        phone1.checkPrice();
        phone2.checkPrice();
        phone3.checkPrice();
    } 
}