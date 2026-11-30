package strings_easy;

import java.util.HashMap;

public class RomanToInteger {

	    public int romanToInt(String str) {
	        int val = 0, n = str.length() - 1;

	        HashMap<Character, Integer> map = new HashMap<>();
	        map.put('I', 1);
	        map.put('V', 5);
	        map.put('X', 10);
	        map.put('L', 50);
	        map.put('C', 100);
	        map.put('D', 500);
	        map.put('M', 1000);

	        for (int i = n; i > 0; i--) {
//	            if (map.get(str.charAt(i)) >= map.get(str.charAt(i - 1))) {
//	                val += map.get(str.charAt(i));
//	            } else {
//	                val -= map.get(str.charAt(i));
//	            }
	        	
	        	if (map.get(str.charAt(i)) > map.get(str.charAt(i - 1))) {
	        	    val -= map.get(str.charAt(i - 1));
	        	} else {
	        	    val += map.get(str.charAt(i));
	        	}
	        }

	        val += map.get(str.charAt(0));

	        return val;
	    
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RomanToInteger obj = new RomanToInteger();
		String str = "MCMXCIV";
		String str2 = "LVIII";
		int res = obj.romanToInt(str);
		System.out.println(res);
	}

}
