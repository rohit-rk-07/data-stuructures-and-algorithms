package strings_easy;

public class ValidParanthesis {
	
	public boolean validParanthesis(String str) {
		
		int n = str.length(), counter = 0;
		for(int i=0;i<n;i++) {
			if(str.charAt(i) == '(') counter++;
			else if(str.charAt(i) == ' ') continue;
			else counter--;
		}
		if(counter == 0) return true;
		else return false;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ValidParanthesis obj = new ValidParanthesis();
		String str = "()";    		//true
		String str2 = "()[]{}";  	//true
		String str3 = "(]";      	//true
		String str4 = "([])";    	//true
		String str5 = "([)]";		//false
		boolean flag = obj.validParanthesis(str2);
		System.out.println(flag);
	}

}
