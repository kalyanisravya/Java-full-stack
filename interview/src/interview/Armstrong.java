package interview;
public class Armstrong {

    public static void main(String[] args) {

        int n = 1634;   // change number here
        int temp = n;
        int digits = 0;
        int sum = 0;

        // count digits
        while(temp > 0) {
            digits++;
            temp = temp / 10;
        }

        temp = n;

        // Armstrong logic
        while(temp > 0) {

            int rem = temp % 10;
            int power = 1;

            // calculate rem^digits
            for(int i = 1; i <= digits; i++) {
                power = power * rem;
            }

            sum = sum + power;

            temp = temp / 10;
        }

        // check Armstrong
        if(sum == n) {
            System.out.println(n + " is Armstrong Number");
        }
        else {
            System.out.println(n + " is Not Armstrong Number");
        }
    }
}