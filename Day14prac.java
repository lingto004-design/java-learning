
import java.util.ArrayList;


public class Day14prac{

    static class Student{
        String name;
        int age;
        int marks;

         Student(String name, int age, int marks) {
            this.name = name;
            this.age = age;
            this.marks = marks;
        }

        void display(){
            System.out.println("NAME: " + name);
            System.out.println("AGE: " + age);
            System.out.println("MARKS: " + marks);
        }   
    }
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("Lingto",22,55));
        students.add(new Student("Infant",23,95));
        students.add(new Student("Antony",24,85));
        students.add(new Student("Joseph",26,100));
        students.add(new Student("Sagayam",60,98));

        for(int i = 0; i < students.size();i++){
            students.get(i).display();
        }

        Student topper = students.get(0);
        for(int i = 0;i<students.size();i++){
            if(students.get(i).marks > topper.marks){
                topper = students.get(i);
            }
        }
        System.out.println("Topper:" + topper.name);

        for (int i = 0; i < students.size(); i++){
            if(students.get(i).marks > 70){
                System.out.println(students.get(i).name + " -> " + students.get(i).marks);
            }
        }      
        students.remove(2);
System.out.println("=== AFTER REMOVE ===");
for(int i = 0; i < students.size(); i++) {
    students.get(i).display();
}    
boolean found = false;
for(int i = 0; i < students.size(); i++) {
    if(students.get(i).name.equals("Lingto")) {
        found = true;
    }
}
System.out.println("Lingto exists? " + found);
        }
    }
