package binarySearchMedium;

public class Search2DArr {
	
	public boolean searchTarget(int[][] arr, int n, int m, int target) {
		int low = 0; int high = n*m-1;
		
		while(low <= high) {
			int mid = low + (high - low) / 2;
			int row = mid / m;
			int col = mid % m;
			
			if(arr[row][col] == target) return true;
			
			if(arr[row][col] < target) {
				low = mid + 1;
			} else {
				high = mid - 1;
			}
		}
		
		return false;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Search2DArr obj = new Search2DArr();
		int[][] matrix = {
				{3,4,7,9},
				{12,13,16,18},
				{20,21,23,29},
		};
		boolean flag = obj.searchTarget(matrix, matrix.length, matrix[0].length, 23);
		System.out.println(flag);
	}

}
