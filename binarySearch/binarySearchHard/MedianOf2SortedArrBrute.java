package binarySearchHard;

import java.util.ArrayList;

public class MedianOf2SortedArrBrute {
	
	public double findMedian(int[] arr1, int[] arr2, int n1, int n2) {
		
		int i = 0, j = 0, n = n1 + n2;
		ArrayList<Integer> arr3 = new ArrayList<>();;
		while(i<n1 && j<n2) {
			if(arr1[i] < arr2[j]) arr3.add(arr1[i++]);
			else arr3.add(arr2[j++]);
		}
		while(i<n1) arr3.add(arr1[i++]);
		while(j<n2) arr3.add(arr2[j++]);
		
		if(n % 2 == 1) return arr3.get(n/2);
//		else return arr3.get(n/2) + arr3.get(n)/2-1;
		else return (arr3.get(n/2) + arr3.get((n/2)-1)) / 2.0;
		
	}

	public static void main(String[] args) {
		MedianOf2SortedArrBrute obj = new MedianOf2SortedArrBrute();
		int[] arr1 = {1,3,4,7,10,12};
		int[] arr2 = {2,3,6,15};
		double res = obj.findMedian(arr1, arr2, arr1.length, arr2.length);
		System.out.println(res);
	}

}
