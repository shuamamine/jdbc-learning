//Delete
import java.sql.*;
import java.io.*;
class ConOra
{
		Connection con;
		Statement stmt;
		public void showData()
		 {
			//DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			try
			{
				String driver="oracle.jdbc.driver.OracleDriver";
				Class.forName(driver);
				String url="jdbc:oracle:thin:@localhost:1521:xe";
				String userid="system";
				String password=""; // enter ur password between quotes
				con=DriverManager.getConnection(url,userid,password);
				stmt=con.createStatement();
				
				System.out.println("Enter emp no. to be deleted");
				int empno=Integer.parseInt(br.readLine());
				String query="DELETE FROM EMP1 WHERE EMPNO='"+empno+"'";
				int rn=stmt.executeUpdate(query);
				if(rn>0)
				{
					System.out.println("Deleted");
				}
				else
				{
					System.out.println("Not Found");
				}
				con.close();
			}
			catch(Exception e)
			{
				System.err.println(e);
			}
		 }
}
class Demo
{
	public static void main(String[] args)
	{
		ConOra co=new ConOra();
		co.showData();
	}
}