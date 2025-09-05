import java.sql.*; 
import java.sql.Connection;
import java.sql.DriverManager;


public class CreateTable {

public static void main(String[] args) {
		
		try 
		{
			//loaded the driver:
					Class.forName("com.mysql.cj.jdbc.Driver");
			
			//creating a connection
			String url =  "jdbc:mysql://localhost:3306/mysql";
			String username = "root";
			String password = "root";
			
			Connection con=DriverManager.getConnection(url,username,password);
			

			//created a query:
			String query = "create table ZooDetailsInZoo(AnimalId int(20), Name varchar(200), Age int(20), SpeciesType varchar(200))";
			
			
			Statement stmt =con.createStatement();
			stmt.executeUpdate(query);
			
			System.out.println("<---Table created in database--->");
			
			
			con.close();
			
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
			
		
		
	}

}
