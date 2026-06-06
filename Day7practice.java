public class Day7practice{

    static  class Phone{
        String brand;
        String model;
        int price;
        boolean isAndroid;

        public Phone(String brand,String model,int price ,boolean isAndroid) {
            this.brand = brand;
            this.model = model;
            this.price = price;
            this.isAndroid = isAndroid;
            }

            void display(){
                System.out.println("Brand : " + brand);
                System.out.println("Model : " + model);
                System.out.println("Price : " + price);
                System.out.println("isAndroid : " + isAndroid);
                System.out.println("--------------------");
        }


        void checkPrice(){
            if(price >= 20000){
                System.out.println(brand +" - PREMIUM PHONE");
            }else{
                System.out.println(brand +" - BUDGET PHONE");
            }
        }


        
    }
    public static void main(String[] args) {
        Phone phone1 = new Phone("Redmi","Note10",20000,true);
        Phone phone2 = new Phone("iphone","15pro",52000,false);
        Phone phone3 = new Phone("Samsung","s22ultra",125000,true);
        Phone phone4 = new Phone("Nothing","N10",30000,true);

        phone1.display();
        phone2.display();
        phone3.display();
        phone4.display();


        phone1.checkPrice();
        phone2.checkPrice();
        phone3.checkPrice();
        phone4.checkPrice();

    }
}