public class MethodsClass {
	public String evenOdd(int n) {
		if(n % 2 == 0) return "even";
		else return"odd";
	}
	
	int factorial(int n) {
		int fact = 1;
		for(int i=n;i>1;i--) fact *= i;
		return fact;
	}
	
	public static void main(String[] args) {
		MethodsClass obj = new MethodsClass();
//		System.out.println(obj.evenOdd(6));
		System.out.println(obj.factorial(6));
	}
}