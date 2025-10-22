package in.sp.main;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.sp.beans.Student;
public class main {
	public static void main(String[] args)
	{
	String config_loc = "/in/sp/resources/applicationContext.xml";
	ApplicationContext context = new ClassPathXmlApplicationContext(config_loc);

	Student std1 = (Student) context.getBean("stdId"); 
	std1.display();
	
	System.out.println("-----------------");
	
	Student std2 = (Student) context.getBean("stdId"); 
	std2.display();
	}
	
	
	
	//1. spring-beans-xxx.jar
	// spring-core-xxx.jar
	// 3. spring-context-xxx.jar
	// 4. commons-logging-xxx.jar
	//5. spring-expression-xxx.jar
}
