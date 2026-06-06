public class Day16prac{
    public static void main(String[] args) {
        
        String sentence = " my name is vasanth kumar  ";
        System.out.println("===Length===");
        System.out.println("Length: " + sentence.length());
        String trimmed = sentence.trim();
        System.out.println("Trimmed: " + trimmed);
        System.out.println("===CASE===");
        System.out.println("Uppercase: " +sentence.trim().toUpperCase());
        System.out.println("===Replace===");
        System.out.println("Replaced: " + sentence.trim().replace("vasanth", "vijay"));
        System.out.println("===Split===");
        String [] words = trimmed.split(" ");
        for(int i = 0;i<words.length;i++){
            System.out.println(words[i]);
        }
        System.out.println("===Contains===");
        System.out.println("Has Kumar? : " + sentence.trim().contains("kumar"));

        System.out.println("===2Character===");
        System.out.println("First2char: " +sentence.trim().charAt(0)+" , "+sentence.trim().charAt(1) );

        String reversed  = "";
        for(int i = trimmed.length()-1; i >=0; i--){
            reversed = reversed + trimmed.charAt(i);
        }
            System.out.println("Reversed:" + reversed);
        System.out.println("Is palindrome? " + trimmed.equals(reversed));
        int count = 0;
        for(int i = 0; i < trimmed.length(); i++){
            char c = trimmed.charAt(i);
            if(c=='a'||c=='e'||c=='i'
            ||c=='o'||c=='u') {
                count++;
            }
        }
        System.out.println("Vowels: " + count);
        System.out.println("");

    }

}