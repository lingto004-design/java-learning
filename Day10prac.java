public  class Day10prac{
    static class Student{

        private String name;
        private int age;
        private int marks;
        private String email;

        public Student(String name, int age, int marks, String email) {
            this.name = name;
            this.age = age;
            this.marks = marks;
            this.email = email;
        }

        String  getName(){ return name; }
        int getAge(){return age;}
        int getMarks(){return marks;}
        String getEmail(){return email;}

        void setAge(int newAge){
            if(newAge >=15 && newAge <=30){
                this.age = newAge;
                System.out.println(" Validated and Eligible..." + age);
            }else{
                System.out.println("Validated and not Eligible..." + age);
            }
        }
        void setMarks(int newMarks){
            if(newMarks >=0 && newMarks<=100){
                this.marks=newMarks;
                System.out.println("Allowed..." + marks);
            }else{
                System.out.println("Not allowed..." + marks);
            }
        }
        void setEmail(String newEmail){
            if(newEmail.contains("@")){
                this.email = newEmail;
                System.out.println("Emial correct..." + email);
            }else{
                System.out.println("Please ensure present of @ " + email);
            }
        }
        
        void display(){
            System.out.println("Name : " + name);
            System.out.println("Age : " + age);
            System.out.println("Marks : " + marks);
            System.out.println("Email : " + email);
            System.out.println("--------------------");
        }

        void getGrade(){
            if(marks >=90){
                System.out.println("Grade :A+");
            }else if(marks >=80){
                System.out.println("Grade :A");
            } else if(marks >=70){
                System.out.println("Grade :B");
            }else if(marks >=60){
                System.out.println("Grade :c");
            }else{
                System.out.println("FAIL");
            }
        }

        void isPass(){
            if(marks>= 50){
                System.out.println("True");
            }
            else{
                System.out.println("False");
            }
            

        }  
    }
    public static void main(String[] args) {
        Student s1 = new Student("ANTONIO",12,98,"Antonio@gmail.com");
        Student s2 = new Student("Mussolini",60,49,"Mussolinigmail.com");
        Student s3 = new Student("Hitler",40,80,"Hitler@gmail.com");
        s1.display();
        s2.display();
        s3.display();

        System.out.println("---Student details---");
        s1.setAge(150);
        s1.setMarks(70);
        s1.setEmail("hitlr@gmail.com");

        s2.setAge(20);
        s2.setMarks(40);
        s2.setEmail("musgmail.com");

        s3.setAge(50);
        s3.setMarks(98);
        s3.setEmail("antonio@gmail.com");

        s1.getGrade();
        s2.getGrade();
        s3.getGrade();

        
        
    }
}
