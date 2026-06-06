public class Day12{
    interface payable {
        double calculateBonus();
        void showPayslip();
    } 
    

    interface Reportable {
        void generateReport();
    }
    static abstract class Employee implements payable,Reportable {

        private String  name;
        private int age;
        private int salary;
        private String department;

        Employee(String name,int age,int salary, String department){
            this.name = name;
            this.age = age;
            this.salary = salary;
            this.department = department;

    }

    String getName(){
        return name;
    }
    int getAge(){
        return age;
    }
    int getsalary(){
        return salary;
    }
    String getDepartment(){
        return department;
    }

    void setSalary(int newSalary){
        if(newSalary > 0 ){
            this.salary = newSalary;
            System.out.println("salary updated: " + salary);
        } else{
            System.out.println("Invalid salary!");
        }
    }
    void display(){
        System.out.println("Name: "+ name);
        System.out.println("Age: "+ age);
        System.out.println("Salary : "+ salary );
        System.out.println("Department :" + department);
    }

    abstract void work();   
}
static class Manager extends Employee {
    private int teamSize;

    Manager(String name, int age,int salary,int teamSize) {
        super(name, age, salary,"Management");
        this.teamSize = teamSize;
    }

    @Override
    void work(){
        System.out.println(getName() + "is managing team of " + teamSize + "people");
    }
    @Override
        public double  calculateBonus(){
            return getsalary() * 20.0/100;
        }

    @Override
    public void showPayslip(){
        System.out.println("===PAYSLIP===");
        display();
            System.out.println("Team   : " + teamSize);
            System.out.println("Bonus  : "
            + calculateBonus());
            System.out.println("Total  : "
            + (getsalary() + calculateBonus()));
            System.out.println("---------------");
    }
    @Override
        public void generateReport() {
            System.out.println(getName()
            + " Report: Managing " + teamSize
            + " developers in "
            + getDepartment());
        }
    }
    static class Developer extends Employee {
        private String language;
        private int projectsCompleted;

        Developer(String name, int age, int salary,
                  String language,
                  int projectsCompleted) {
            super(name, age, salary, "Engineering");
            this.language = language;
            this.projectsCompleted = projectsCompleted;
        }

        @Override
        void work() {
            System.out.println(getName()
            + " is coding in " + language);
        }

        @Override
        public double calculateBonus() {
            if(projectsCompleted >= 5) {
                return getsalary() * 15.0 / 100;
            } else {
                return getsalary() * 10.0 / 100;
            }
        }

        @Override
        public void showPayslip() {
            System.out.println("=== PAYSLIP ===");
            display();
            System.out.println("Language : " + language);
            System.out.println("Projects : "
            + projectsCompleted);
            System.out.println("Bonus    : "
            + calculateBonus());
            System.out.println("Total    : "
            + (getsalary() + calculateBonus()));
            System.out.println("---------------");
        }

        @Override
        public void generateReport() {
            System.out.println(getName()
            + " Report: Completed "
            + projectsCompleted
            + " projects in " + language);
        }
    }
    static class Intern extends Employee {
        private String collegeName;
        private int internshipMonths;

        Intern(String name, int age, int salary,
               String collegeName,
               int internshipMonths) {
            super(name, age, salary, "Internship");
            this.collegeName = collegeName;
            this.internshipMonths = internshipMonths;
        }

        @Override
        void work() {
            System.out.println(getName()
            + " is learning and assisting team");
        }

        @Override
        public double calculateBonus() {
            return getsalary() * 5.0 / 100;
        }

        @Override
        public void showPayslip() {
            System.out.println("=== PAYSLIP ===");
            display();
            System.out.println("College  : "
            + collegeName);
            System.out.println("Duration : "
            + internshipMonths + " months");
            System.out.println("Bonus    : "
            + calculateBonus());
            System.out.println("Total    : "
            + (getsalary() + calculateBonus()));
            System.out.println("---------------");
        }

        @Override
        public void generateReport() {
            System.out.println(getName()
            + " Report: Interning from "
            + collegeName + " for "
            + internshipMonths + " months");
        }
    }
    public static void main(String[] args) {

        Manager m1 = new Manager(
                     "Lingto", 30, 80000, 10);
        Manager m2 = new Manager(
                     "Infant", 35, 90000, 15);

        Developer d1 = new Developer(
                       "Antony", 25, 60000,
                       "Java", 6);
        Developer d2 = new Developer(
                       "Priya", 24, 55000,
                       "React", 3);

        Intern i1 = new Intern(
                    "Gil", 21, 15000,
                    "Sri Sairam", 6);

        Employee[] employees = {m1, m2, d1, d2, i1};

        System.out.println("=== ALL PAYSLIPS ===");
        for(int i = 0; i < employees.length; i++) {
            employees[i].showPayslip();
        }

        System.out.println("=== DAILY WORK ===");
        for(int i = 0; i < employees.length; i++) {
            employees[i].work();
        }

        
        System.out.println("=== REPORTS ===");
        for(int i = 0; i < employees.length; i++) {
            employees[i].generateReport();
        }

        Employee richest = employees[0];
        for(int i = 1; i < employees.length; i++) {
            if(employees[i].getsalary()
               > richest.getsalary()) {
                richest = employees[i];
            }
        }
        System.out.println("=== HIGHEST PAID ===");
        System.out.println(richest.getName()
        + " → ₹" + richest.getsalary());

        System.out.println("=== SALARY UPDATE ===");
        d1.setSalary(70000);
        d2.setSalary(-5000); 
    }
}


