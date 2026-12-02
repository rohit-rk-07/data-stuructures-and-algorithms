import java.util.Scanner;

public class Patterns {
	
	public void pattern1() {
		for(int i=0;i<=5;i++) {
			for(int j=0; j<5-i; j++) {
				System.out.print(" ");
			}
			for(int j=0;j<i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	public void pattern2()  {
		for(int i=0;i<=5;i++) {
			for(int j=0;j<=5;j++) {
				if(i+j == (5+1)) System.out.print("*");
				else System.out.print(" ");
			}
			System.out.println();
		}
	}
	
	public void pattern3() {
		for(int i=0;i<=5;i++) {
			for(int j=0;j<=5;j++) {
				if(i==j) System.out.print("*");
				else System.out.print(" ");
			}
			System.out.println();
		}
	}
	
	public void pattern4() {
		for(int i=1;i<=5;i++) {
			for(int j=1;j<5-i;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print(" * ");
			}
			System.out.println();
		}
	}
	
	public void pattern5() {
		int num = 1;
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print((num++)+" ");
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		Patterns obj = new Patterns();
		obj.pattern5();
	}

}
