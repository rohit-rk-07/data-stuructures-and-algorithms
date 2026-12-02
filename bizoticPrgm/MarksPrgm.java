import java.util.Scanner;

public class MarksPrgm {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int m1, m2, m3, m4, m5;
		System.out.print("Enter the 1st subject mark : ");
		m1 = in.nextInt();
		System.out.print("Enter the 2nd subject mark : ");
		m2 = in.nextInt();
		System.out.print("Enter the 3rd subject mark : ");
		m3 = in.nextInt();
		System.out.print("Enter the 4th subject mark : ");
		m4 = in.nextInt();
		System.out.print("Enter the 5th subject mark : ");
		m5 = in.nextInt();
		
		int total = m1+m2+m3+m4+m5;
		float avg = (float) total / 5;
		
		if(avg > 40) {
			System.out.println("You Are Passed");
		} else {
			System.out.println("You are Failed");
		}
		System.out.println("Total marks: "+total);
		System.out.println("Average marks: "+avg);
	}

}
