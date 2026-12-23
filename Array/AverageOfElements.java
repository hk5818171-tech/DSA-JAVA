import java.util.*;

class AverageOfElements
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the size of array: ");
		int size = sc.nextInt();
		int arr[] = new int[size];
		
		System.out.println("Enter Array Elements: ");
		for(int i=0; i<size; i++)
		{
			arr[i] = sc.nextInt();
		}

		System.out.println("The Array is: ");
		for(int i=0; i<size; i++)
		{
			System.out.print(arr[i] +" ");
		}

		int sum = 0;
		double average;
		//Sum of elements
		System.out.println();
		for(int i=0; i<size; i++)
		{
			sum = sum + arr[i];
		}

		average = (double) sum / size;
		System.out.println("Average = " + average);
			
	}
}
	
	