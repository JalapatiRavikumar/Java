package in.sp.main;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import in.sp.main.dao.UserDao;
import in.sp.main.entity.User;

@SpringBootApplication
public class SpringBootProjectJdbccurd1Application implements CommandLineRunner
{
	@Autowired
	private UserDao userDao;

	public static void main(String[] args) {
		SpringApplication.run(SpringBootProjectJdbccurd1Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception 
	{
		
		
		//.................INSERTION.........................//
//	User user1 = new User("deepak", "deepak@gmail.com", "male", "delhi");
//		
//		boolean status = userDao.insertUser(user1);
//		if(status)
//		{
//			System.out.println("user inserted sucessfull");
//		}
//		else
//		{
//			System.out.println("user not inserted due to some error");
//		}
		
		
		
		
		
		
		
		//...................updation...........................//
		
//		
//		User user = new User("deepak","deepak@gmail.com","male","chandigarh");
//		boolean status = userDao.updateUser(user);
//		if(status)
//		{
//			System.out.println("updation sucess");
//		}
//		else
//		{
//			System.out.println("updation failed");
//		}
		
		
		
		
		//......................DELETION.................................//
		
//		
//		boolean status = userDao.deleteUserByEmail("amit@gmail.com");
//		if(status)
//		{
//			System.out.println("updation sucess");
//		}
//		else
//		{
//			System.out.println("updation failed");
//		}
//		
		
	
		
		
		//................select one user...................................//
		
		
//		User user=userDao.getUserByEmail("deepak@gmail.com");
//		System.out.println("Name :"+user.getName());
//		System.out.println("Email :"+user.getEmail());
//		System.out.println("Gender :"+user.getGender());
//		System.out.println("City :"+user.getCity());
//	
		
		
		
		
		//................select all users....................//
		List<User> list = userDao.getAllUsers(); for (User user: list);
		for(User user : list)
		{
			System.out.println("Name: "+user.getName());
			System.out.println("Email: "+user.getEmail());
			System.out.println("Gender: "+user.getGender());
			System.out.println("City: "+user.getCity());
			System.out.println("-----------------------");
			
			
			return;
		}
	}

}









