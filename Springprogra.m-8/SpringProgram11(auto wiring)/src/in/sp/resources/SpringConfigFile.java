package in.sp.resources;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Address;
import in.sp.beans.Student;
import in.sp.beans.Subjects;

@Configuration
public class SpringConfigFile {
	
	@Bean
	public Address createAddrObj1()
	{
	Address addr = new Address();
		
		addr.setHouseno(100); 
		addr.setCity("delhi");
		addr.setPincode (123321);
		
	return addr;
	}
	
	
	
	@Bean
	public Address createAddrObj2()
	{
	Address addr = new Address();
		
		addr.setHouseno(200); 
		addr.setCity("hyd");
		addr.setPincode (124313);
		
	return addr;
	}
	
	
	@Bean
	public Subjects createSubjObj()
	{
		Subjects subj = new Subjects();
		
		List<String> subjects_list = new ArrayList<String>();
		subjects_list.add("java");
		subjects_list.add("python");
		subjects_list.add("c++");
		
		
		subj.setSubjects(subjects_list);
		return subj;
	}
	
	
	
	@Bean
	public Student createStdObj() 
	{
	Student std = new Student();
	
		std.setName("Deepak");
		std.setRollno(101);
//no need using of autowiring		std.setAddress (createAddrObj());   //manually DI
//		std.setSubjects(createSubjObj());   m
	return std;
	
	}
}
