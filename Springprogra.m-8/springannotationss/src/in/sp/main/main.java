package in.sp.main;
import org.springfreamework.context.ApplicationContext;

import in.sp.beans. Student;

public class main {
	public static void main(String[] args)
	{
	String resource_file_path = "/in/sp/resources/applicationContext.xml";
	ApplicationContext context = new ClassPathXmlApplicationContext(resource_file_path);
	Student std =(Student) context.getBean("student"); std.display();
	}
	

}
