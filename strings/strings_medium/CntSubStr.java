package strings_medium;

public class CntSubStr {
	
	public int subStrs(String str) {
		int cnt = 0, n = str.length();
		
		for(int i=0;i<n;i++) {
			String temp = "";
			for(int j=i;j<n;j++) {
				temp += str.charAt(j);
				System.out.print(temp+" ");
				cnt++;
			}
			System.out.println("");
		}
		
		return cnt;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CntSubStr obj = new CntSubStr();
		int cnt = obj.subStrs("aabc");
		System.out.println("\n"+cnt);
	}

}
