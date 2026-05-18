package sortings;
//bubble sort is a sorting algorithm it repeatedly compares adjacent elements and swaps them if the elements are 
//in wrong order and largest element move to the end
public class Task2 {

	public static void main(String[] args) {
		int a[] = {7,4,3,8,2,9};
		int temp = 0;

		for(int i = 0; i < a.length - 1; i++) {


			for(int j = 0; j <a.length-i-1; j++) {

				if(a[j] > a[j+1]) {
					  temp=a[j];
					  a[j]=a[j+1];
					  a[j+1]=temp;
				}
			}

			
		}

		for(int num : a) {
			System.out.print(num + " ");
		}

	}

}
