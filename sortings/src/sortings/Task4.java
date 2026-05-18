package sortings;
//insertion sort is a simple sorting algorithm where you build sorted array one element at a time,just like 
//how arrange playing cards in your hand
// imagine you have a cards 
//->you take one card at a time
//->compare it with already arranged card
//->placed at correct position
public class Task4 {

	public static void main(String[] args) {
		int a[]= {5,3,4,1};//3 5 4 1
		int key,j;
		
		for (int i = 1; i < a.length; i++) {
		    key = a[i];
		    j = i;

		    while (j > 0 && a[j-1] > key) {
		        a[j] = a[j-1];  // shift right
		        j--;
		    }

		    a[j] = key;  // insert key
		}	
		for(int c:a) {
			System.out.print(c+" ");
		}

	}
	

}
