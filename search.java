//Search
import java.sql.*;
import java.io.*;
class ConOra
{
		Connection con;
		Statement stmt;
		ResultSet rs;
		public void searchData()
		 {
			 BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
			//DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
			try
			{
				System.out.print("Enter EMPNO. to be searched :");
				int empno=Integer.parseInt(br.readLine());
				String driver="oracle.jdbc.driver.OracleDriver";
				Class.forName(driver);
				String url="jdbc:oracle:thin:@localhost:1521:xe";
				String userid="system";
				String password=""; // enter ur password between quotes
				con=DriverManager.getConnection(url,userid,password);
				stmt=con.createStatement();
				String query="SELECT * FROM EMP1 WHERE EMPNO="+empno;
				rs=stmt.executeQuery(query);
				
				if(rs.next())
				{
					System.out.printf("\n%-15s%-15s%-15s%10s","EMPNO","ENAME","JOB","SAL");
					System.out.printf("\n%-15s%-15s%-15s%10s","-----","-----","---","---");
					System.out.printf("\n%-15d%-15s%-15s%10.2f",rs.getInt("EMPNO"),rs.getString("ENAME"),rs.getString("JOB"),rs.getDouble("SAL"));
				}
				else
				{
					System.out.println("not found");
					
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
		co.searchData();
	}
}