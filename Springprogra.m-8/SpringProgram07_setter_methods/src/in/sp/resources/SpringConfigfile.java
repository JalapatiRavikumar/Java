package in.sp.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Address;
import in.sp.beans.Student;

@Configuration
public class SpringConfigfile {
	
	@Bean
	public Address createADDObj()
	{
		Address addr = new Address();
		
		addr.setHouseno(100);
		addr.setCity("delhi");
		addr.setPincode(12345);
		
		return addr;
	}
	
	@BeanS
	public Student createSetObj()
	{
		Student std = new Student();
		std.setRollno(101);
		std.setName("deepak");
		std.setAddress(createADDObj());
		
		return std;
	}
	

}

//
//
////package in.sp.resources;
////import org.springframework.context.annotation.Bean;
////@Configuration
////public class SpringConfigFile
////{
////@Bean
////public Address createAddrObj()
////{
////Address addr = new Address (200, "Chandigarh", 123211);
////return addr;
////}
////@Bean
////public Student createStdObj()
////{
////Student std = new Student(102, "Rahul", createAddrObj());
////return std;