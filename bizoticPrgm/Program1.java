import java.util.Scanner;

public class Program1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Name: ");
		String name = sc.next();
		System.out.print("Course: ");
		String course = sc.next();
		System.out.println("Hello there! " + name + " from " + course);
	}
}
