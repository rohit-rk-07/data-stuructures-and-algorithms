import java.util.Scanner;

public class RevNum {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.print("Enter the number: ");
		int num = in.nextInt();
		int rev = 0;
		int copy = num;
		while(copy != 0) {
			int temp = copy % 10; //extraction
			rev = rev * 10 + temp; // storing in rev var
			copy /= 10; // reduction
		}
		System.out.println("reversed number: "+rev);
		in.close();
		
		if(rev == num) {
			System.out.println("Palindrome number");
		} else {
			System.out.println("Not a Palindrome number");
		}
	}

}
