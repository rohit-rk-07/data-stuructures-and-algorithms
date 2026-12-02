import java.util.Scanner;

public class MarksPrgm2 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int n, m, total=0;
		System.out.print("Enter total subjects: ");
		n = in.nextInt();
		
		for(int i=1;i<=n;i++) {
			System.out.println("Enter marks of " +i+ " :");
			m = in.nextInt();
			total += m;
		}
		float avg = (float) total / n;
		if(avg > 40) System.out.println("You're passed");
		else System.out.println("You're failed\n");
		
		System.out.println("Average :"+ avg);
		System.out.println("Total: "+total);
		in.close();
	}
}
