import java.util.Scanner;


public class ReplaceSubString{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the input String : ");
		String str = sc.nextLine();
		
		System.out.print("Enter the subString to replace : ");
		String oldStr = sc.nextLine();
		
		System.out.print("Enter the new subString : ");
		String newStr = sc.nextLine();
		
		int index = str.indexOf(oldStr);
		
		if(index != -1){
			String result = str.substring(0, index) 
               + newStr 
               + str.substring(index + oldStr.length());

			System.out.println(result);
		}
		
	}
}