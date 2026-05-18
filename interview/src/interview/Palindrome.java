package interview;

public class Palindrome {

	public static void main(String[] args) {
		int n=252;
		int n1=n;
		int r=0;
		int k=0;
		while(n>0) {
			r=n%10;
			k=(k*10)+r;
			n=n/10;
			
		}
		if(k==n1) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("not");
		}
	}

}
