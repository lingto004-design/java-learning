public class Day9prac{
    static class Employee{
        String name;
        int salary;

        Employee(String name,int salary){
            this.name = name;
            this.salary = salary;
        }

        void work(){
            System.out.println("working... Employee");
        }
        void display(){
            System.out.println("Name : " + name);
            System.out.println("Salary : " + salary);
        }
    }

    static class Manager extends Employee{
        int teamSize;

        public Manager( String name, int salary,int teamSize) {
            super(name, salary);
            this.teamSize = teamSize;
        }

        @Override
        void work(){
            System.out.println("working...Manager");
        }

        @Override
        void display(){
            super.display();
            System.out.println("Team size : " + teamSize);
            System.out.println("--------------");
        } 
    }
    static class Developer extends Employee {
        String programmingLanguage;

        public Developer( String name, int salary,String programmingLanguage) {
            super(name, salary);
            this.programmingLanguage = programmingLanguage;
        }

        @Override
        void work(){
            System.out.println("working...Developer");
        }

        @Override
        void display(){
            super.display();
            System.out.println("Programming Language: " + programmingLanguage);
            System.out.println("-------------");
        } 
    }

    static class Designer extends Employee {
        String designTool;

        public Designer( String name, int salary,String designTool) {
            super(name, salary);
            this.designTool = designTool;
        }

        @Override
        void work(){
            System.out.println("working...Designer");
        }

        @Override
        void display(){
            super.display();
            System.out.println("Design tool : " + designTool);
        }
}
static  class Bonus{
    int Amount(int a,int b){
        return a + b;
    }

    int Amount(int a,int b,int c){
        return a + b+ c;
    }

    Double Amount(double a,double  b){
        return a + b ;
    }
}
public static void main(String[] args) {
    Manager m1 = new Manager("Infant",50000,25);
    Developer d1 = new Developer("Jerson",40000,"Java");
    Designer D1 = new Designer("angel",30000,"solid works");
    System.out.println("---ROLE---");
    m1.display();
    d1.display();
    D1.display();

    System.out.println("---Work---");
    m1.work();
    d1.work();
    D1.work();

    Bonus B1 = new Bonus();
    System.out.println("-------BONUS Amount-------");
    System.out.println(B1.Amount(10000,1000));
    System.out.println(B1.Amount(10000, 1000,1000));
    System.out.println(B1.Amount(10000.02, 10000));
}
}