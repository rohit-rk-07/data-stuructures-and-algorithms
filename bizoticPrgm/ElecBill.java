import java.util.Scanner;

public class ElecBill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no.of units consumed");
		int units = sc.nextInt();
		
		if(units == 100) {
			int result = 100*5;
			System.out.println("total bill: "+result);
		} else if(units == 200) {
			System.out.println("total bill: "+ (100 * 7));
		} else {
			int result = (100 * 5) + (100 * 7) + (units-200)*10;
			System.out.println("Total bill: "+result);
		}
		sc.close();
	}

}
