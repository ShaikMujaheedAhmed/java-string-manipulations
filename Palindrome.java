import java.util.Scanner;


public class Palindrome{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the input String : ");
		String originalStr = sc.nextLine();
		originalStr.toLowerCase();
		int end = originalStr.length()-1;
		String reverseStr = "";
		
		for(int i = end;i>=0;i--){
				char ch = originalStr.charAt(i);
				System.out.print(ch);
				
				reverseStr += String.valueOf(ch);
				/*if (reverseStr == originalStr){
					System.out.println(" palindrome");
		        }
				else {
					System.out.println("not a palindrome");
				}*/
		}
		if (reverseStr.equals(originalStr)){
					System.out.println(" palindrome");
		        }
				else {
					System.out.println("not a palindrome");
				}
		
		
		
	} 
}