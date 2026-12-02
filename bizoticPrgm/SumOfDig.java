import java.util.Scanner;

public class SumOfDig {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int num;
		System.out.println("Enter the number: ");
		num = in.nextInt();
		int sum = 0;
		int copy = num;
		while(num != 0) {
			int temp = num % 10;
			sum += temp;
			num /= 10;
		}
		System.out.println("sum of a "+copy+" is " + sum);
		in.close();
	}
}
