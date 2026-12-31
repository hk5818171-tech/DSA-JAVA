import java.util.*;
class RemoveCharAtPosition{
	public static void main(String args[]){
		String str = "happy";
		int removeIndex = 2;
		String result = "";
		int len = str.length();

		for(int i = 0; i < len; i++){
			if( i == removeIndex){
				continue;
			}

		result = result + str.charAt(i);
		}

		System.out.println("Original: " + str);
		System.out.println("After Removed: " + result);
	}
}		