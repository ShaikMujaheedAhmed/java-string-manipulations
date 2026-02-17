import java.util.Scanner;

public class CharacterFrequency1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.nextLine();

        str = str.toUpperCase();   // To match expected output
        String processed = "";     // To track counted characters

        for(int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            // Check if already counted
            if(processed.indexOf(ch) == -1) {

                int count = 0;

                for(int j = 0; j < str.length(); j++) {
                    if(str.charAt(j) == ch) {
                        count++;
                    }
                }

                System.out.println(ch + " - " + count);

                processed += ch;   // Mark as counted
            }
        }
    }
}
