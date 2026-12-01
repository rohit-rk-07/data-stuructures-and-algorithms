package strings_medium;

public class BeautyOfSubStr {
	
	public int getMinCnt(int[] freq) { // returns the minimum count char, here like 'c'
		int minCnt = Integer.MAX_VALUE;
		for(int i=0;i<26;i++) {
			if(freq[i] != 0) {
				minCnt = Math.min(minCnt, freq[i]);
			}
		}
		return minCnt;
	}
	
	public int getMaxCnt(int[] freq) { // returns the maximum count char, here like 'a'
		int maxCnt = 0;
		for(int i=0;i<26;i++) {
			maxCnt = Math.max(maxCnt, freq[i]);
		}
		return maxCnt;
	}

	public int findBeauty(String str) {
		int n = str.length();
		int sum = 0;
		
		for(int i=0;i<n;i++) {
			int[] freq = new int[26];
			for(int j=i;j<n;j++) {
				freq[str.charAt(j) - 'a']++; //incrementing cnt char on its index like a-1.
				int beauty = getMaxCnt(freq) - getMinCnt(freq); // gettin the max count and min count, of max char and min char.
				sum += beauty;
			}
		}
		
		return sum;
	}
	
	public static void main(String[] args) {
		BeautyOfSubStr obj = new BeautyOfSubStr();
		int res = obj.findBeauty("aabcb");
		System.out.println(res);
	}

}
