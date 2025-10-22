package in.sp.main.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.swing.tree.RowMapper;
import javax.swing.tree.TreePath;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Repository;

import in.sp.main.entity.User;

@Repository
public class UserDao {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
//	public boolean insertUser(User user)
//	{
//		boolean status = false;
//		try
//		{
//			String INSERT_SQL_QUERY = "INSERT INTO users(name, email, gender, city) VALUES(?,?,?,?)";
//			int count = jdbcTemplate.update(INSERT_SQL_QUERY, user.getName(),user.getEmail(),user.getGender(),user.getCity());
//			if(count > 0)
//			{
//				status = true;
//			}
//			else
//			{
//				status = false;
//			}
//		}
//		catch(Exception e)
//		{
//			status = false;
//			e.printStackTrace();
//		}
//		return status;
//	}
	
	
	
	
	  //update user//
//	public boolean updateUser(User user)
//	{
//		boolean status = false;
//		try
//		{
//			String UPDATE_SQL_QUERY = "UPDATE users SET name=?, gender=?, city=? WHERE EMAIL=?";
//			int count = jdbcTemplate.update(UPDATE_SQL_QUERY, user.getName(), user.getGender(), user.getCity(), user.getEmail());
//			if(count>0)
//			{
//				status = true;
//			}
//			else
//			{
//				status = false;
//			}
//		}
//		catch(Exception e)
//		{
//			status = false;
//			e.printStackTrace();
//		}
//		return status;
//	
//	}
	
	
	
	
	
	
//	
//	public boolean deleteUserByEmail(String Email)
//	{
//		boolean status = false;
//		try
//		{
//			String Delete_SQL_QUERY = "DELETE FROM users WHERE email=?";
//			int count = jdbcTemplate.update(Delete_SQL_QUERY, Email);
//			if(count>0)
//			{
//				status = true;
//			}
//			else
//			{
//				status = false;
//			}
//		}
//		catch(Exception e)
//		{
//			status = false;
//			e.printStackTrace();
//		}
//		return status;
//	
//	}
//	
	
	
	
	
//	public User getUserByEmail(String email)
//	{
//		String Select_SQL_QUERY = "SELECT * FROM users WHERE  email=?";
//		jdbcTemplate.query(Select_SQL_QUERY, null);
//		
//	}
//	public static final class UserRowMapper implements RowMapper
//
//	{

//		public User mapRow(ResultSet rs, int rowNum)throws SQLEception
//		{
//			User user = new User("name", "email", "gender", "city");
//			user.setName(rs.getString("name"));
//			user.setEmail(rs.getString("email"));
//			user.setGender(rs.getString("gender"));
//			user.setCity(rs.getString("city"));
//			
//			return user;
//		}
		
		
		
		

//		@Override
//		public User getRowsForPaths(TreePath[] path) {
//			
//				User user = new User("name", "email", "gender", "city");
//				user.setName(rs.getString("name"));
//				user.setEmail(rs.getString("email"));
//				user.setGender(rs.getString("gender"));
//				user.setCity(rs.getString("city"));
//				
//				return user;
//		}

		
		
		
	
		public boolean deleteUserByEmail(String Email)
		{
			return status;
		}
			boolean status = false;
			public List<Map<String, Object>> getUserByEmail (String email)
			{
				String SELECT_SQL_QUERY = "SELECT * FROM users WHERE email=?";
				return jdbcTemplate.queryForList(SELECT_SQL_QUERY, new UserRowMapper(), email);
			}
			
			public List<User> getAllUsers()
			{
				String SELECT_SQL_QUERY = "SELECT FROM users";
				return jdbcTemplate.query(SELECT_SQL_QUERY, new UserRowMapper());
			}
			
			
		 		public static final class UserRowMapper implements RowMapper
				{
				public User mapRow (ResultSet rs, int rowNum) throws SQLException
			{
				User user = new User("name", "email", "gender", "city");
				user.setName(rs.getString("name"));
				user.setEmail(rs.getString("email")); 
				user.setGender(rs.getString("gender"));
				user.setCity(rs.getString("city"));
				return user;
				}

//			
			}
		}
	}

}
