import java.util.*;

class MaximumElement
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

		System.out.println();

		int max = 0;
		for(int i=0; i<size; i++)
		{
			if(arr[i] > max)
			{
				max = arr[i];
			}
		}

		System.out.println("Maximum Element is : "+max);
	
	}
}