public class Day4prac{

    static int  calculateArea(int length , int width){
            return length*width;
    }

    static boolean  isEven(int number){
        if(number % 2 == 0){
            return true;
        }else{
            return false;
        }
    }
    static int findHighest(int[]numbers){
            int highest = numbers[0];
            for(int i = 1; i < numbers.length; i++) {
        if(numbers[i] > highest) {
            highest = numbers[i];
        }
    }
    return highest;
        
        
        
    }
    public static void main(String[] args) {
        int area = calculateArea(2,10);
        System.out.println("Area : " + area);

        System.out.println("is 4 even : " + isEven(4));
        int[]number = {45,54,78,67};
        System.out.println("highest: " + findHighest(number));
    }
}
