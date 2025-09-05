import java.sql.Connection;
import java.sql.DriverManager;

public class ZooDetails {

	public static void main(String[] args) {
		
		try 
		{
			//loaded the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//creating a connection
			String url =  "jdbc:mysql://localhost:3306/mysql";
			String username = "root";
			String password = "root";
			
			Connection con=DriverManager.getConnection(url,username,password);
			
			if(con.isClosed()) {
				System.out.println("Connection is closed");
			}else {
				System.out.println("Connection is created");
			}
			
			
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
			
		
		

	}


}
