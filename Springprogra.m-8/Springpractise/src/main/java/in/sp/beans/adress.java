package in.sp.beans;

public class adress {
	
	private int houseno;
	private String street;
	private String name;
	
	
	public int getHouseno() {
		return houseno;
	}
	public void setHouseno(int houseno) {
		this.houseno = houseno;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public void demo()
	{
		System.out.println("houseno :"+houseno);
		System.out.println("street: "+street);
		System.out.println("name :"+name);
	}
	
	

}
