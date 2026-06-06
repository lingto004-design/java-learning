public class Day3practice{
    public static void main(String[] args) {
        int[] numbers = {45,78,23,91,56};
        for(int i=0;i<numbers.length;i++){
            if(numbers[i] > 50){
                System.out.println(numbers[i]);

            }
        }

        int sum = 0;
        for(int i = 0;i < numbers.length;i++){
            sum = sum +numbers[i];


            if(numbers[i] % 2 == 0){
            System.out.println("EVEN NUMBER");
        }else{
            System.out.println("ODD NUMBER");
        }
        }
        
        System.out.println(sum);

       
    }

}