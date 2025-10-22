package in.sp.main;

import org.springframework.context.ApplicationContext;

import in.sp.beans.Student;

public class main {
	
	public static void main(String[] args)
	{
		applicationContext context = new ClassPathXmlapplicationContext("/in/sp/resources/applicationContext.xml");
		Student std = (Student)context.getBean("stdId");
		
		std.display();
	}

}
