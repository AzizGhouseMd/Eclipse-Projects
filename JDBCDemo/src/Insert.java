import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Insert {

	public static void main(String[] args) throws SQLException, ClassNotFoundException, IOException {
		
		try {
		    	int choice=0;
			 zoo z = new zoo();
			 do {
			 System.out.println("*****Select an Option***** \n Press 1-Insertertion  \n Press 2-Update Details \n Press 3-Deletion \n Press 4-display details \n Press 5-Exit");
			 Scanner choicein = new Scanner(System.in);
			 choice = choicein.nextInt();
			 
			 switch (choice) {
			 
			 case 1: 
				 z.getZoodetails();
				 z.insertdata();	
				 break;
			 case 2:
				 z.updateZooDetails();
				 break;
			 case 3:
				 z.deleteZooDetails();
				 break;
			 case 4:
				 z.displayZooDetails();
				 break;
			 case 5:
				 System.out.println("Exiting");
				 break;
				 default:
					 System.out.println("Warning: Pls Select correct option");
			 }
		}	while(choice!=5);
	}
		catch(Exception e){
			
			System.out.println(e.getMessage());
			
		}
		
		
	}
}

class zoo{
	
	private String AnimalId;
	private String Name;
	private String Age;
	private String SpeciesType;

	public void getZoodetails() throws IOException {
		
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter AnimalId");
		AnimalId=br.readLine();
		
		System.out.println("Enter Name");
		Name =br.readLine();
		
		System.out.println("Enter Age");
		Age =br.readLine();
		
		System.out.println("Enter SpeciesType");
		SpeciesType =br.readLine();
		
		
	}
	
	public void insertdata() throws ClassNotFoundException, SQLException{
		dbmsconnection dbmsconnect = new dbmsconnection("jdbc:mysql://localhost:3306/mysql","root","root");
		Connection con= dbmsconnect.getConnection();
		
		String query1 = "insert into ZooDetails(AnimalId, Name, Age, SpeciesType) values(?,?,?,?)";
		PreparedStatement ps=con.prepareStatement(query1);
		
		ps.setString(1,AnimalId);
		ps.setString(2,Name);
		ps.setString(3,Age);
		ps.setString(4,SpeciesType);
		ps.execute();
		System.out.println("<---Values Inserted Sucessfully--->");
		
		dbmsconnect.closeConnection(con, ps);
		
		
	}
	
	//Updating the details in zooDetails
	
	public void updateZooDetails() throws ClassNotFoundException, SQLException {
		
		try {
			
			dbmsconnection dbmsconnect = new dbmsconnection("jdbc:mysql://localhost:3306/mysql","root","root");
			Connection con= dbmsconnect.getConnection();
			System.out.println("Enter Animal Name");
			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
			String inputname =br.readLine();
			
			System.out.println("Enter new SpeciesType");
			String inputSpecies=br.readLine();
			String sql = "update zoodetails set SpeciesType= ? where Name =? AnimalId =? Age =?";
			
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, inputSpecies);
			ps.setString(2, inputname);
			
			
			int i = ps.executeUpdate();
			if(i>0) {
				System.out.println("<---Values Updated Successfully--->");
				
			}
			else {
				
				System.out.println("No such data found in database");
				
			}
			
			dbmsconnect.closeConnection(con, ps);
			
		}catch (Exception e) {
			
			System.out.println(e.getMessage());
		}	
	}
	
	
	//Deleting the data in zoo
	
	public void deleteZooDetails() throws ClassNotFoundException, SQLException {
		
		try {
			dbmsconnection dbmsconnect = new dbmsconnection("jdbc:mysql://localhost:3306/mysql","root","root");
			Connection con= dbmsconnect.getConnection();
			
			System.out.println("Enter name to delete data");
			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
			String inputname =br.readLine();
			
			String sql="delete from zoodetails where name=?;";
			PreparedStatement ps= con.prepareStatement(sql);
			ps.setString(1,inputname);
			int i=ps.executeUpdate();
			if (i>0) {
				System.out.println("<---Values deleted Succesfully--->");
			}
			else {
				System.out.println("No Such record in database");
			}
			dbmsconnect.closeConnection(con, ps);
			
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
	}

	
	//display details that in ZooDetails
	
	public void displayZooDetails() throws ClassNotFoundException, SQLException {
		try {
			dbmsconnection dbmsconnect = new dbmsconnection("jdbc:mysql://localhost:3306/mysql","root","root");
			Connection con= dbmsconnect.getConnection();
			
			String sql="select * from zoodetails";
			Statement stmt =con.createStatement();
			
			ResultSet set=stmt.executeQuery(sql);
			while(set.next()) {
				int AnimalId=set.getInt(1);
				String Name=set.getString(2);
				int Age =set.getInt(3);
				String SpeciesType = set.getString(4);
				
				System.out.println("AnimalId: "+ AnimalId);
				System.out.println("Name: "+ Name);
				System.out.println("Age: "+ Age);
				System.out.println("SpeciesType: " + SpeciesType);
				System.out.println("------------------------------------");
			}
			
			
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	
		
	}
}

class dbmsconnection{
	
	String url;
	String username;
	String password;
	
	public dbmsconnection(String url, String username, String password) {
		super();
		this.url = url;
		this.username = username;
		this.password = password;
	}

	public Connection getConnection() throws ClassNotFoundException, SQLException 
	{
		
		Connection con=null;
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection(url,username,password);
		System.out.println("<-----Connected Sucessfully----->");
		return con;
	}
	
	public void closeConnection(Connection con, Statement ps) throws SQLException 
	
	{
	ps.close();
	con.close();
	System.out.println("<--Connection is closed-->");
	}
}

