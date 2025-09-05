import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class InsertDataUsingDynamic {

	public static void main(String[] args) {
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			
			
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/mysql","root","root");
			
			//create a query
			
			String query1 = "insert into ZooDetails(AnimalId, Name, Age, SpeciesType) values(?,?,?,?)";
			
			//to get the PreparedStatement
			
			PreparedStatement ps=con.prepareStatement(query1);
			
			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
			System.out.println("Enter AnimalId");
			String AnimalId=br.readLine();
			
			System.out.println("Enter Name");
			String Name =br.readLine();
			
			System.out.println("Enter Age");
			String Age =br.readLine();
			
			System.out.println("Enter SpeciesType");
			String SpeciesType =br.readLine();
			
			
			ps.setString(1,AnimalId);
			ps.setString(2,Name);
			ps.setString(3,Age);
			ps.setString(4,SpeciesType);
			
			
			
			ResultSet Rs= ps.executeQuery("SELECT * FROM zoodetails");
			while(Rs.next())
				System.out.println(Rs.getString(1)+"   "+ Rs.getString(2)+"  "+Rs.getString(3)+"  "+Rs.getString(4));
			
			
			
			System.out.println("<---Values are inserted--->");
			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}












if(i>0) {
	System.out.println("Values Updated Successfully");
	
}
else {
	
	System.out.println("No such data found in database");
	
}

