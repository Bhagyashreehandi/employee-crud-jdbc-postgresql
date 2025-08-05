package Customer_Table;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Employee {
	 private static final String url= "jdbc:postgresql://localhost:5432/School";
	    private static final String user = "postgres";
	    private static final String pass = "123";
	    
	    public void create(int id, String name, String job, String country, long phone) {
	        String sql = "INSERT INTO employee (id, name, job, country, phone) VALUES (?, ?, ?, ?, ?)";

	        try {
	            Class.forName("org.postgresql.Driver");
	            try (Connection conn = DriverManager.getConnection(url, user, pass);
	                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

	                pstmt.setInt(1, id);
	                pstmt.setString(2, name);
	                pstmt.setString(3, job);
	                pstmt.setString(4, country);
	                pstmt.setLong(5, phone);

	                int rows = pstmt.executeUpdate();
	                System.out.println(rows + " row(s) inserted.");
	            }
	        } catch (ClassNotFoundException | SQLException e) {
	            e.printStackTrace();
	        }
	    }
	    public void read(int id)
	    {
	    	 String sql = "Select * from employee where id=?";
	    	 try {
	    		 Class.forName("org.postgresql.Driver");
	    		 try(Connection conn=DriverManager.getConnection(url,user,pass);
	    				 PreparedStatement stmt=conn.prepareStatement(sql)){
	    			    stmt.setInt(1, id);
	    			 ResultSet resultSet=stmt.executeQuery();
	    			 while(resultSet.next())
	    			 {
	    				 System.out.println("Employee Id is "+resultSet.getInt(1));
	    				 System.out.println("Employee name is "+resultSet.getString(2));
	    				 System.out.println("Employee Job is "+resultSet.getString(3));
	    				 
	    			 }
	    	 }
	    	 
	    	 }
	    	 catch (ClassNotFoundException | SQLException e) {
		            e.printStackTrace();
		        }
	    	 }
	    public void update(int id, String country,String job)
	    {
	    	String sql="Update employee set country =? ,job=? where id=? ";
	    	try {
	    		Class.forName("org.postgresql.Driver");
	    		try(Connection conn=DriverManager.getConnection(url,user,pass);
	    				PreparedStatement stmt= conn.prepareStatement(sql)) {
	    			stmt.setString(1, country );
	    			stmt.setString(2, job);
	    			stmt.setInt(3, id);
	    			stmt.execute();
	    			
	    		}
	    	}
	    	 catch (ClassNotFoundException | SQLException e) {
		            e.printStackTrace();
		        }
	    	
	    }
	    public void delete(int id) {
	    	String sql="Delete from employee where id=?";
	    	try {
	    		Class.forName("org.postgresql.Driver");
	    		try(Connection conn=DriverManager.getConnection(url,user,pass);
	    				PreparedStatement stmt=conn.prepareStatement(sql)){
	    			stmt.setInt(1, id);
	    			stmt.execute();
	    					
	    				}
	    	}
	    	catch (ClassNotFoundException | SQLException e) {
	            e.printStackTrace();
	        }
	    	
	    }
	    public static void main(String[] args)
	    { 
	    	Employee e=new Employee();
//	    	e.create(6,"Ravi","Developer" , "USA", 98943555);
//	    	e.create(2,"Sanvi","Tester" , "UK", 98893555);
//	    	e.create(3,"Adi","QA" , "USA", 98943515);
//	    	e.create(4,"Ravi","Devops" , "USA", 98943555);
//	    	
	    	e.read(3);
	    	e.update(2,"India" , "SoftwareEnginerr");
	    	e.delete(1);
	    	
	    }

}
