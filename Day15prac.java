
import java.util.HashMap;

public class Day15prac{

    public static void main(String[] args) {
        HashMap<String,Integer>studentGrades  = new HashMap<>();
        studentGrades.put("infant",80);
        studentGrades.put("jerson",90);
        studentGrades.put("Antony",100);
        studentGrades.put("jaison",60);
        studentGrades.put("wilson",89);
        studentGrades.put("samuel",70);

        System.out.println("===ALL MARKS===");
        for(String name : studentGrades.keySet()){
            System.out.println(name + " -> " + studentGrades.get(name)); 
        }
        System.out.println("===Topper===");
        String topper ="";
        int highest = 0;
        for(String name: studentGrades.keySet()){
            if(studentGrades.get(name) > highest){
                highest = studentGrades.get(name);
                topper = name;
            }
        }
        System.out.println("Topper: " + topper
        + " with " + highest);


        System.out.println("===Below 50===");
        for(String name:studentGrades.keySet()){
            if(studentGrades.get(name) < 50){
                System.out.println(name + "-> "+ studentGrades.get(name));
            }
        }
        studentGrades.put("jerson",100);
        System.out.println("Updated Marks: " + studentGrades.get("jerson"));

        studentGrades.remove("samuel");
        System.out.println("Remaining size:"+ studentGrades.size());

        System.out.println("Has Lingto? " + studentGrades.containsKey("Lingto"));

        HashMap<String,String>cityPhone = new HashMap<>();
        cityPhone.put("Chennai","044");
        cityPhone.put("mumbai","022");
        cityPhone.put("Bangalore","011");
        cityPhone.put("Delhi","080");

        for(String city: cityPhone.keySet()){
            System.out.println( city +" : " + cityPhone.get(city));
        }
        System.out.println("Chennai code: " + cityPhone.get("Chennai"));


    }   
}