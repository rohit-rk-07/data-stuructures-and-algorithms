package binarySearchMedium;

public class Search2DArr_II_Opti {
	
	public boolean search2DArrII(int[][] matrix, int target) {
		int n = matrix.length, m = matrix[0].length;
		int row = 0, col = m-1;
		
		while(row < n && col >= 0) {
			if(matrix[row][col] == target) return true;
			else if(matrix[row][col] < target) row++;
			else col--;
		}
		return false;
	}

	public static void main(String[] args) {
		
		Search2DArr_II_Opti obj = new Search2DArr_II_Opti();
		int[][] matrix = {{-1, 3}};
		boolean flag = obj.search2DArrII(matrix, 3);
		System.out.println(flag);
	}

}
