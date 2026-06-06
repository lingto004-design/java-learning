public class Day6practice{
    static class Student{
        String name;
        int age;
        int marks;
        String city;



       void display(){
        System.out.println(" Name : " + name);
        System.out.println(" Age : " + age );
        System.out.println("Marks : " + marks);
        System.out.println("City : " + city);
        System.out.println("----------------");
       }

       void getGrade(){
        if(marks>=90){
            System.out.println("GRADE : A+ ");
        }else if (marks>=80) {
            System.out.println("GRADE : A ");
        }else if(marks>=70){
            System.out.println("GRADE : B ");
        }else if(marks >=60){
            System.out.println("GRADE : C ");
        }else{
            System.out.println(" FAIL. ");
        }
       }

       void isEligible(){
        if(marks>=50 && age>=18){
            System.out.println("ELIGIBLE");
        }else{
            System.out.println("NOT ELIGIBLE");
        }
       }
    }

       public static void main(String[] args) {
           Student student1 = new Student();
           student1.name="Dhoni";
           student1.age=65;
           student1.marks=77;
           student1.city="chennai";

           Student student2 = new Student();
           student2.name="Jaddu";
           student2.age=40;
           student2.marks=66;
           student2.city="Delhi";

           Student student3 = new Student();
           student3.name="Kohli";
           student3.age=45;
           student3.marks=89;
           student3.city="Bengaluru";

           Student student4 = new Student();
           student4.name="Hardik";
           student4.age=39;
           student4.marks=55;
           student4.city="Mumbai";

           Student student5 = new Student();
           student5.name="Gil";
           student5.age=25;
           student5.marks=100;
           student5.city="Lucknow";


           student1.display();
           student2.display();
           student3.display();
           student4.display();
           student5.display();

           student1.getGrade();
           student2.getGrade();
           student3.getGrade();
           student4.getGrade();
           student5.getGrade();

           student1.isEligible();
           student2.isEligible();
           student3.isEligible();
           student4.isEligible();
           student5.isEligible(); 

           Student[] students = {student1,student2,student3,student4,student5}; 
           System.out.println("=== ALL STUDENTS ===");
           for(int i=0; i < students.length;i++) {
            students[i].display();
           }

        Student topper = students[0];
        for(int i=1;i< students.length;i++){
       if(students[i].marks > topper.marks) {
        topper = students[i];
       }
       }
       System.out.println("===TOPPER===");
       System.out.println("Name : " + topper.name);
       System.out.println("Marks : " + topper.marks);
    
}
}