import java.util.Scanner;

class StringLength{
	public static void main(String[] args){

	Scanner sc = new Scanner(System.in);

	System.out.print("Enter a String: ");
	String str = sc.nextLine();

	int count = 0;

	for(int i = 0; ; i++){
		try{
			str.charAt(i);
			count ++;
		}

		catch(StringIndexOutOfBoundsException e){
			break;
		}
	}

	System.out.println("Length = " + count);
	
	}
}	




