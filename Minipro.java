import  java.util.ArrayList;
import java.util.HashMap;

public class Minipro{
    static class InvalidMarksException extends  Exception{

         InvalidMarksException(String message) {
            super(message);
        }
    }

static class Student{
    private String name;
    private int age;
    private int marks;
    private String city;

    Student(String name,int age,int marks, String city)throws InvalidMarksException{
        if(marks < 0 || marks > 100){
            throw new InvalidMarksException("Marks must be 0-100!");
        }
        this.name = name;
        this.age = age;
        this.marks = marks;
        this.city = city;
    }
    String getName(){ return name;}
    int getAge() { return age; }
    int getMarks() { return marks; }
    String getCity() { return city; }

    void setMarks(int newMarks)
        throws InvalidMarksException {
            if(newMarks < 0 || newMarks > 100) {
                throw new InvalidMarksException(
                "Marks must be 0-100!");
            }
            this.marks = newMarks;
            System.out.println("Marks updated: "
            + marks);
        }
        String getGrade() {
            if(marks >= 90) return "A+";
            else if(marks >= 80) return "A";
            else if(marks >= 70) return "B";
            else if(marks >= 60) return "C";
            else if(marks >= 50) return "D";
            else return "FAIL";
        }

        boolean isPass() {
            return marks >= 50;
        }

        void display() {
            System.out.println("Name  : " + name);
            System.out.println("Age   : " + age);
            System.out.println("Marks : " + marks);
            System.out.println("City  : " + city);
            System.out.println("Grade : "
            + getGrade());
            System.out.println("Status: "
            + (isPass() ? "PASS" : "FAIL"));
            System.out.println("----------");
        }
}
     static class StudentManager{

        private ArrayList<Student> students = new ArrayList<>();
         private HashMap<String, Integer> gradeCount= new HashMap<>();
         void addStudent(Student s) {
            students.add(s);
            System.out.println("Added: "
            + s.getName());
        }
        void displayAll() {
            if(students.size() == 0) {
                System.out.println(
                "No students found!");
                return;
            }
            System.out.println("Total students: "
            + students.size());
            for(int i = 0;
                i < students.size(); i++) {
                students.get(i).display();
            }
        }
        void findTopper() {
            Student topper = students.get(0);
            for(int i = 1;
                i < students.size(); i++) {
                if(students.get(i).getMarks()
                   > topper.getMarks()) {
                    topper = students.get(i);
                }
            }
            System.out.println("Topper: "
            + topper.getName()
            + " with " + topper.getMarks());
        }
        void findFailed() {
            System.out.println("=== FAILED ===");
            boolean anyFailed = false;
            for(int i = 0;
                i < students.size(); i++) {
                if(!students.get(i).isPass()) {
                    students.get(i).display();
                    anyFailed = true;
                }
            }
            if(!anyFailed) {
                System.out.println(
                "No failed students!");
            }
        }
        void searchStudent(String name) {
            System.out.println("=== SEARCH ===");
            boolean found = false;
            for(int i = 0;
                i < students.size(); i++) {
                if(students.get(i).getName()
                .equalsIgnoreCase(name)) {
                    students.get(i).display();
                    found = true;
                }
            }
            if(!found) {
                System.out.println( name + " not found!");
            }
        }
        void removeStudent(String name) {
            for(int i = 0;
                i < students.size(); i++) {
                if(students.get(i).getName()
                .equalsIgnoreCase(name)) {
                    students.remove(i);
                    System.out.println(
                    " Removed: " + name);
                    return;
                }
            }
            System.out.println( name + " not found!");
        }
        void gradeReport() {
            gradeCount.clear();
            for(int i = 0;
                i < students.size(); i++) {
                String grade = students
                .get(i).getGrade();
                if(gradeCount
                .containsKey(grade)) {
                    gradeCount.put(grade,
                    gradeCount.get(grade) + 1);
                } else {
                    gradeCount.put(grade, 1);
                }
            }
            System.out.println("=== GRADES ===");
            for(String grade :
                gradeCount.keySet()) {
                System.out.println(grade
                + " → "
                + gradeCount.get(grade)
                + " students");
            }
        }
     }
     public static void main(String[] args) {

        StudentManager manager
        = new StudentManager();

        System.out.println("=== ADDING ===");
        try {
            manager.addStudent(new Student(
            "Lingto", 22, 85, "Chennai"));
            manager.addStudent(new Student(
            "Antony", 21, 92, "Madurai"));
            manager.addStudent(new Student(
            "Priya", 22, 45, "Bengaluru"));
            manager.addStudent(new Student(
            "Gil", 23, 78, "Mumbai"));
            manager.addStudent(new Student(
            "Infant", 22, 95, "Chennai"));
            manager.addStudent(new Student(
            "Joseph", 24, 38, "Delhi"));

            manager.addStudent(new Student(
            "Invalid", 20, 150, "Chennai"));

        } catch(InvalidMarksException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("=== ALL ===");
        manager.displayAll();

        System.out.println("=== TOPPER ===");
        manager.findTopper();

        manager.findFailed();

        manager.searchStudent("Lingto");
        manager.searchStudent("Ravi");

        manager.gradeReport();

        System.out.println("=== REMOVE ===");
        manager.removeStudent("Priya");
        System.out.println("Remaining: "
        + manager.students.size());

        System.out.println("=== UPDATE ===");
        try {
            manager.students.get(0)
            .setMarks(95);
            manager.students.get(0)
            .setMarks(150);
        } catch(InvalidMarksException e) {
            System.out.println(  e.getMessage());
        }
    }
}
