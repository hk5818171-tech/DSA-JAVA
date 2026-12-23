import java.util.*;

class EvenAndOddElements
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

		int evenSize =size / 2;
		int oddSize = size - evenSize;
		int Even[] = new int[evenSize];
		int Odd[] = new int[oddSize];

		int even=0, odd=0 , e=0, o = 0;
		for(int i = 0; i<size; i++)
		{
			if(arr[i] %2 ==0)
			{
				even = even + 1;
				Even[e++] = arr[i];
			}

			else
			{
				odd = odd + 1;
				Odd[o++] = arr[i];
			}
		}
			
		System.out.println("There are "+even+" even elements.");
		for( e=0; e<evenSize; e++)
		{
			System.out.print(Even[e] + " "); 
		}

		System.out.println();
		System.out.println("There are " + odd + " odd elements.");
		for(o =0; o<oddSize; o++)
		{
		System.out.print(Odd[o] + " ");
		}
	}
}