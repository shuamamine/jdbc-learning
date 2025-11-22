import java.sql.*;
import java.io.*;
class ConOra
{
		Connection con;
		PreparedStatement psmt;
		
		public void showData()
		{
			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
			try
			{
				String driver="oracle.jdbc.driver.OracleDriver";
				Class.forName(driver);
				
				String url="jdbc:oracle:thin:@localhost:1521:xe";
				String userid="system";
				String password=""; // enter ur password between quotes
				con=DriverManager.getConnection(url,userid,password);
				
				System.out.println("Enter emp no. to be deleted");
				int empno=Integer.parseInt(br.readLine());
				
				String query="DELETE FROM EMP1 WHERE EMPNO=?";
				psmt=con.prepareStatement(query);
				psmt.setInt(1,empno);
				int rn=psmt.executeUpdate();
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