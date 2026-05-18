package interview;

public class  RemoveDuplicates{

    public static void main(String[] args) {
        int[] a = {1, 2,2, 3, 3, 2, 1, 4,5};

        for (int i = 0; i < a.length; i++) {
            int j;

            // check previous elements
            for (j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    break;
                }
            }

            // if not found in previous, print it
            if (i == j) {
                System.out.println(a[i]);
            }
        }
    }
}
