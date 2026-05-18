package sortings;

import java.util.Arrays;
//merge sort is a divide and conquire sorting algorithm it divides array into two smaller halfs and sorts each half 
//recursively and merge fully sorted array

public class Task3 {
	public  static  void  divide(int[]a) {
		if(a.length==1) {
			return;
		}
		int[]left=new int[a.length/2];
		int[]right=new int[a.length-left.length];
		int i;
		for(i=0;i<left.length;i++) {
			left[i]=a[i];
			
		}
		for(int j=0;j<right.length;j++) {
			right[j]=a[i++];
		}
		divide(left);
		divide(right);
		merge(left,right,a);
		
		
	}
	public static void merge(int[]l,int[]r,int[]a) {
		int i=0;
		int j=0;
		int k=0;
		while(i<l.length && j<r.length) {
			if(l[i]<r[j]) {
				a[k++]=l[i++];
			}
			else {
				a[k++]=r[j++];
			}
		}
		while(i<l.length) {
			a[k++]=l[i++];
		}
		while(j<r.length) {
			a[k++]=r[j++];
		}
		
	}

	public static void main(String[] args) {
		int a[]= {5,6,4,3};
		divide(a);
		System.out.println(Arrays.toString(a));

	}

}
