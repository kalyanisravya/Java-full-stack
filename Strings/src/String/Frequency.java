package String;

public class Frequency {

	public static void main(String[] args) {
		String a[]= {"java","sql","java","phython","java"};
		String target="java";
		int count=0;
		for(int i=0;i<a.length;i++) {
			if(a[i].equals(target)) {
				count++;
			}
		}
		System.out.println("count:"+ count);

	}

}
