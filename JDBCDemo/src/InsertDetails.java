import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertDetails {

	public static void main(String[] args) {
	
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			String url =  "jdbc:mysql://localhost:3306/mysql";
			String username = "root";
			String password = "root";
			
			Connection con=DriverManager.getConnection(url,username,password);
			
			//create a query
			
			String query1 = "insert into ZooDetails(AnimalId, Name, Age, SpeciesType) values(?,?,?,?)";
			
			//to get the PreparedStatement
			
			PreparedStatement pstmt=con.prepareStatement(query1);
			
			pstmt.setInt(1, 1);
			pstmt.setString(2, "Python");
			pstmt.setInt(3, 10);
			pstmt.setString(4, "Snakes");
			
			String query2 = "insert into ZooDetails(AnimalId, Name, Age, SpeciesType) values(?,?,?,?)";
			pstmt.setInt(1, 2);
			pstmt.setString(2, "Tiger");
			pstmt.setInt(3, 10);
			pstmt.setString(4, "BengalTiger");
			
			pstmt.executeUpdate();
			
			System.out.println("---Values Inserted---");
			
			con.close();	
			
		}catch (Exception e) {
			e.printStackTrace();
		}

	}

}
