package strings_medium;

public class BeautyOfSubStr {
	
	public int getMinCnt(int[] freq) {
		int minCnt = Integer.MAX_VALUE;
		for(int i=0;i<26;i++) {
			if(freq[i] != 0) {
				minCnt = Math.min(minCnt, freq[i]);
			}
		}
		return minCnt;
	}
	
	public int getMaxCnt(int[] freq) {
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
				freq[str.charAt(j) - 'a']++;
				int beauty = getMaxCnt(freq) - getMinCnt(freq);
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
