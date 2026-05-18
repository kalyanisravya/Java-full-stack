package oops;

public class Task3 {

	public static void main(String[] args) {
	Task31 t=new Task31();
	Task31 s=new Task31();
	t.setContact(9573207489L);
	t.setName("sravya");
	t.setEmail("sravya123@gmail.com");
	
	System.out.println("CONTACT NUMBER:"+t.getContact());
	System.out.println("NAME:"+t.getName());
	System.out.println("EMAIL:"+t.getEmail());
	System.out.println("PASSPORT NUMBER:"+t.getPassportnumber());
	System.out.println("**********************************************");
	
	s.setContact(6303207489L);
	s.setName("Ajay");
	s.setEmail("Ajay43@gmail.com");
	
	
	System.out.println("CONTACT NUMBER:"+s.getContact());
	System.out.println("NAME:"+s.getName());
	System.out.println("EMAIL:"+s.getEmail());
	System.out.println("PASSPORT NUMBER:"+s.getPassportnumber());
	
	
	
	

	}

}
