package String;

public class VowelConso {

	public static void main(String[] args) {
		String str="aaeiiooukdm";
		int vowel=0;
		int conso=0;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch>='A'&& ch<='Z') {
				ch=(char)(ch+32);
			}
			
			if(ch>='a'&& ch<='z') {
				if(ch=='a'|| ch=='e'|| ch=='i'||ch=='o'||ch=='u')	{
					vowel++;
					}
				else {
					conso++;
				}
				}
		}
		System.out.println("vowels:"+vowel);
		System.out.println("conso:"+conso);

	}

}
