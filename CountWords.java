import java.util.Scanner;


public class CountWords{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the input String : ");
		String str = sc.nextLine();
		int count = 0;
		
		for(int i = 0 ; i<str.length();i++){
			char ch = str.charAt(i);
			if(ch == ' '){
				count++;
			}
		}System.out.println("the number of words in string is : "+(count+1));
	}
}
		