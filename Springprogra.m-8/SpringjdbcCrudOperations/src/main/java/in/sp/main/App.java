package in.sp.main;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import in.sp.beans.Student;
import in.sp.resources.SpringConfigFile;

public class App 
{
   

	public static void main( String[] args )
    {

    	
     ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfigFile.class);
  
    JdbcTemplate JdbcTemplate = context.getBean(JdbcTemplate.class);
    
//	int std_rollno = 101;
//	String std_name="deepak";
//	float std_marks = 91.5f;
//	
//	int std_rollno1 = 102;
//	String std_name1="deep";
//	float std_marks1 = 91.67f;
//   
//    String insert_sql_query = "Insert into student values(?,?,?)";
//  
//		int count = JdbcTemplate.update(insert_sql_query, std_rollno, std_name, std_marks);
//		int count1 = JdbcTemplate.update(insert_sql_query, std_rollno1, std_name1, std_marks1);
//    if(count>0)
//    {
//    	System.out.println("insertion sucess");
//    }
//    else
//    {
//    	System.out.println("insertion failed");
//    }
//    
    
    
//    float marks =98.3f;
//    int rollno= 101;
//    
//    String update_sql_query = "UPDATE student SET std_marks=? WHERE std_roll=?"; 
//    int count =JdbcTemplate.update(update_sql_query, marks, rollno); 
//    if(count > 0)
//    {
//    	System.out.println("updation success");
//    }
//    else
//    {
//    	System.out.println("updation failed");
//    } 
    
    
     
    

//    int rollno= 101;
//    
//    String delete_sql_query = "delete from student where std_roll=?"; 
//    int count =JdbcTemplate.update(delete_sql_query, rollno); 
//    if(count > 0)
//    {
//    	System.out.println("deletion success");
//    }
//    else
//    {
//    	System.out.println("deletion failed");
//    } 
    
    
    
    //select operation
//    String select_sql_query = "SELECT * FROM student";
//    List<Student> std_list = JdbcTemplate.query(select_sql_query, new StudentRowMapper());
//    for(Student std: std_list)
//    {
//	    System.out.println("Rollno: "+std.getRollno());
//	    System.out.println("Name: "+std.getName());
//	    System.out.println("Marks: "+std.getMarks());
//	    System.out.println("---------------------------------- ");
//    	} 
    
    
//    
//    int rollno= 101;
//    String select_sql_query = "select * FROM student where std_roll=?";
//    List<Student> std_list = JdbcTemplate.query(select_sql_query, new StudentRowMapper(),rollno);
//    for(Student std: std_list)
//    {
//	    System.out.println("Rollno: "+std.getRollno());
//	    System.out.println("Name: "+std.getName());
//	    System.out.println("Marks: "+std.getMarks());
//	    System.out.println("---------------------------------- ");
//    	} 
    
    
    
    
    
    
    int rollno= 102;
    String select_sql_query = "select * FROM student where std_roll=?";
    Student std = JdbcTemplate.queryForObject(select_sql_query, new StudentRowMapper(),rollno);
    
	    System.out.println("Rollno: "+std.getRollno());
	    System.out.println("Name: "+std.getName());
	    System.out.println("Marks: "+std.getMarks());
	    System.out.println("---------------------------------- ");
    	
    }
}