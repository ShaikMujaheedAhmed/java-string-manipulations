import java.util.Scanner;


public class RemoveCapital{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the input String : ");
		String str = sc.nextLine();
		String result = "";
		
		for(int i = 0; i<str.length();i++){
			char ch = str.charAt(i);
			if(!(ch >='A' && ch <= 'Z')){
				result += ch;
			}
		}
		System.out.println(result);
	}
}