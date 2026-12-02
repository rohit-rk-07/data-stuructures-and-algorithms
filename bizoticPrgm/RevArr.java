import java.util.Scanner;

public class RevArr {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("enter the size of array");
		int n = in.nextInt();
		
		int[] arr = new int[n];
		System.out.println("enter the array elements: ");
		for(int i=0;i<n;i++) arr[i] = in.nextInt();
		
		int left = 0, right=arr.length-1;
		while(left <= right) {
			int temp = arr[left];
			arr[left++] = arr[right];
			arr[right--] = temp;
		}
		
		for(int i=0;i<n;i++) System.out.print(arr[i]+" ");
		
		in.close();
	}

}
