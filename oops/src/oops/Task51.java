package oops;


public class Task51 {
	private long contact;
	private String name;
	private String email;
	private final long passportnumber;
	
	
 
  public Task51(long passportnumber) {
		this.passportnumber=passportnumber;
	}
	public long getContact() {
		return contact;
	}

	public void setContact(long contact) {
		this.contact = contact;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public long getPassportnumber() {
		return passportnumber;
	}

	

}