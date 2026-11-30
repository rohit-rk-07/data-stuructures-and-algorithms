package binarySearchMedium;

public class Search2DArr_II {
	
	public boolean searchTarget(int[] arr, int target) {
		int low = 0, high = arr.length-1;
		while(low <= high) {
			int mid = low + (high - low) / 2;
			
			if(arr[mid] == target) return true;
			
//			if(arr[low] < arr[mid] && arr[mid] < arr[high]) {
				if(arr[mid] < target) {
					low = mid + 1;
				} else {
					high = mid - 1;
				}
//			}
			
		}
		return false;
	}
	
	public boolean search2D(int[][] matrix, int target) {
		for(int i=0;i<matrix.length;i++) {
			boolean flag = searchTarget(matrix[i], target);
			if(flag) return flag;
		}
		return false;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] matrix = {
				{1, 4, 7, 11, 15},
				{2, 5, 8, 12, 19},
				{3, 6, 9, 16, 22},
				{10, 13, 14, 17, 24},
				{18, 21, 23, 26, 30}
		};
		Search2DArr_II obj = new Search2DArr_II();
		boolean res = obj.search2D(matrix, 17);
		System.out.println(res);

	}

}
