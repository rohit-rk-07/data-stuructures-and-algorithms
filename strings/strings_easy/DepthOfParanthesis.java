package strings_easy;

public class DepthOfParanthesis {
	
	public int findDepth(String str) {
		int maxCnt = 0, cnt = 0, n = str.length();
		for(int i=0;i<n;i++) {
			if(str.charAt(i) == '(') cnt++;
			else if(str.charAt(i) == ')') cnt--;
			else continue;
			maxCnt = Math.max(maxCnt, cnt);
		}
		
		return maxCnt;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DepthOfParanthesis obj = new DepthOfParanthesis();
		String str = "(1+(2*3)+((8)/4))+1";
		String str2 = "(1)+((2))+(((3)))";
		String str3 = "()(())((()()))";
		
		int res = obj.findDepth(str3);
		System.out.println(res);
	}

}
