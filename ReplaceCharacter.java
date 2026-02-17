import java.util.Scanner;


public class ReplaceCharacter{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the input String : ");
		String str = sc.nextLine();
		char replace = sc.nextChar();
		String result ="";
	
		
		for(int i = 0; i<str.length();i++){
			char ch = str.charAt(i);
			if(ch == replace){
				result +='a';
			}
			else{
				result += ch;
			}
		}System.out.println(result);
	}
}