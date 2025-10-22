package in.sp.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Address;
import in.sp.beans.Student;

@Configuration
public class SpringConfigFile {
	
	@Bean
	public Address createAddrObj()
	{
	Address addr = new Address();
		
		addr.setHouseno(100); 
		addr.setCity("delhi");
		addr.setPincode (123321);
		
	return addr;
	}
	
	@Bean
	public Student createStdObj() 
	{
	Student std = new Student();
	
		std.setName("Deepak");
		std.setRollno(101);
//no need using of autowiring		std.setAddress (createAddrObj());   //manually DI
		
	return std;
	
	}
}
