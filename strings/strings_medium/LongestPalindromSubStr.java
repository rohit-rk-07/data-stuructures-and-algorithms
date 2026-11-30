package strings_medium;

public class LongestPalindromSubStr {
	
	public int expand(String str, int left, int right) {
		while(left >= 0 && right < str.length() && str.charAt(left) == str.charAt(right)) { // " b a b "
			left--;
			right++;
		}
		return right-left-1;
	}
	
	public String palinSubStr(String str) {
		int n = str.length();
		int start = 0, end = 0;
		
		for(int i=0;i<n;i++) {
			int len1 = expand(str, i, i);
			int len2 = expand(str, i, i+1);
			int len = Math.max(len1, len2);
			
			if(len > (end - start)) {
				start = i - (len - 1) / 2;
				end = i + len/2;
			}
		}
		
		return str.substring(start, end+1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LongestPalindromSubStr obj = new LongestPalindromSubStr();
		String res = obj.palinSubStr("babad");
		System.out.println(res);
	}

}
