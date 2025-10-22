package in.sp.resources;

import org.springframework.context.annotation.Bean;

import org.springframework.context.annotation.Configuration;

import in.sp.beans.Student;
 
 @Configuration
public class SpringConfigFile
{

//	@Bean
//	public Student stdId1()
//	{
//		Student std = new Student();
//		std.setName("Kamal");
//		std.setRollno(103);
//		std.setEmail("kamal@gmail.com");
//		
//		return std;
//	
//	}
//}
	 
	 
		@Bean("stdObj")
		public Student createStdBeanObj()
		{
			Student std3 = new Student();
			std3.setName("Kamal");
			std3.setRollno(103);
			std3.setEmail("kamal@gmail.com");
			
			return std3;
		
		}
	}