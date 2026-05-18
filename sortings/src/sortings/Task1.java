package sortings;
//selection sort is a sorting algorithm that repeatedly selects smallest element from the unsorted array and place its 
// correct position


public class Task1 {

	public static void main(String[] args) {
		int a[] = {7,4,3,8,2,9};
		int temp = 0;

		for(int i = 0; i < a.length - 1; i++) {

			int minIndex = i;  

			for(int j = i + 1; j < a.length; j++) {

				if(a[j] < a[minIndex]) {
					minIndex = j;   // store index, not value
				}
			}

			// swap after inner loop
			temp = a[minIndex];
			a[minIndex] = a[i];
			a[i] = temp;
		}

		for(int num : a) {
			System.out.print(num + " ");
		}
	}
}