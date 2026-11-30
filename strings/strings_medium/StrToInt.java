package strings_medium;

public class StrToInt {
	
	public int strToint(String str) {
		int result = 0, sign = 1, n = str.length();
		
		for(int i=0; i<n; i++) {
			char c = str.charAt(i);
			
			if (c == '-') {
			    sign = -1;
			} else if (c >= '0' && c <= '9') {
			    result = (result * 10) + (c - '0');
			} else {
			    break;
			}
			
		}
		
//		result = sign * result;
//		if(result > Integer.MAX_VALUE) {
//			
//		} else if(result < Integer.MIN_VALUE) {
//			
//		}
		
		return sign * result;
	}

	public static void main(String[] args) {
		
		StrToInt obj = new StrToInt();
		String str = "-123s4";
		int res =  obj.strToint(str);
		System.out.println(res);
	}

}
