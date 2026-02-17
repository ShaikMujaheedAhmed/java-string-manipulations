import java.util.Scanner;


public class CountOccourance{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the input String : ");
		String str = sc.nextLine();
		int count = 0;
		
		for(int i = 0; i<str.length();i++){
			char ch = str.charAt(i);
			if(ch == 'e' || ch == 'E'){
				count++;
				//System.out.println("The occourance of e & E in Str : "+count);
			}
		}System.out.println("The occourance of e & E in Str : "+count);
	}
}