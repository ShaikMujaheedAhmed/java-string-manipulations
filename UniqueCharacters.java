import java.util.Scanner;


public class UniqueCharacters{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the input String : ");
		String str = sc.nextLine();
		//int count = 0;
		
		for(int i = 0 ; i<str.length();i++){
			char ch = str.charAt(i);
			int count = 0;
			for(int j = 0;j<str.length();j++){
				if(ch == str.charAt(j)){
					count++;
				}
			}if(count == 1){
				System.out.print(ch+" ");
			}
		}
	}
}
		