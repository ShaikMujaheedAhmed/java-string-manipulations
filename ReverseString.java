import java.util.Scanner;


public class ReverseString{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the input String : ");
		String str = sc.nextLine();
		str.toLowerCase();
		int end = str.length()-1;
		
		for(int i = end;i>=0;i--){
				char ch = str.charAt(i);
				System.out.print(ch);
		}
		
		
	} 
}