package oops;
class Student implements Cloneable{
	int sid;
	String name;
	Address a;
	public Student(int sid, String name, Address a) {
        this.sid = sid;
        this.name = name;
        this.a = a;
    }

	@Override
	protected Object clone() throws CloneNotSupportedException {
		
		return super.clone();
	}
	
	
}


class Address{
	String city;

	public Address(String city) {
		super();
		this.city = city;
	}

	
}
public class ShalloCopy {
	

	public static void main(String[] args) throws CloneNotSupportedException {
	Address a=new Address("hyderabad");
	 Student s1 = new Student(101, "sravya", a);

		
		Student s2=(Student)s1.clone();
		System.out.println(s1.sid);
		System.out.println(s1.name);
		System.out.println(s1.a.city);
		System.out.println("-----------------------------");
		System.out.println(s2.sid);
		System.out.println(s2.name);
		
		System.out.println(s2.a.city);
		
		
	}

	

}
