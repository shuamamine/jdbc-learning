import java.sql.*;
class ConOra
{
		Connection con;
		Statement stmt;
		ResultSet rs;
		public void showData()
		 {
			//DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
			try
			{
				String driver="oracle.jdbc.driver.OracleDriver";
				Class.forName(driver);
				String url="jdbc:oracle:thin:@localhost:1521:xe";
				String userid="system";
				String password=""; // enter your password betwee the quotes
				con=DriverManager.getConnection(url,userid,password);
				stmt=con.createStatement();
				String query="SELECT EMPNO, ENAME,JOB, SAL FROM EMP1";
				rs=stmt.executeQuery(query);
				
				System.out.printf("\n%-15s%-15s%-15s%10s","EMPNO","ENAME","JOB","SAL");
				System.out.printf("\n%-15s%-15s%-15s%10s","-----","-----","---","---");
				
				while(rs.next())
				{
					System.out.printf("\n%-15d%-15s%-15s%10.2f",rs.getInt("EMPNO"),rs.getString("ENAME"),rs.getString("JOB"),rs.getDouble("SAL"));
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