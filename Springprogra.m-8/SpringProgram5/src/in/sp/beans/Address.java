package in.sp.beans;

public class Address {
		private int houseno;
		private String city;
		private int pincode;
		
		
		public void setHouseno(int houseno) {
			System.out.println("setter method is :"+houseno);
			this.houseno = houseno;
		}
		
		public void setcity(String city) {
			System.out.println("setter method is :"+city);
			this.city = city;
		}
		
		public void setpincode(int pincode) {
			System.out.println("setter method is :"+pincode);
			this.pincode = pincode;
		}
		
		@Override
		public String toString()
		{
			return "#" +houseno+", "+city+" - " +pincode;
		}
		
		 
	

}
