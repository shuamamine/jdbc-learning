import java.sql.*;
import java.io.*;
class ConOra
{
		Connection con;
		PreparedStatement psmt;
		
		public void insData()
		{
			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
			try
			{
				System.out.print("Enter EMPNO :");
				int empno=Integer.parseInt(br.readLine());
				System.out.print("Enter ENAME :");
				String ename=br.readLine();
				System.out.print("Enter JOB :");
				String job=br.readLine();
				System.out.print("Enter SAL :");
				Double sal=Double.valueOf(br.readLine());
		
				String driver="oracle.jdbc.driver.OracleDriver";
				Class.forName(driver);
				
				String url="jdbc:oracle:thin:@localhost:1521:xe";
				String userid="system";
				String password=""; // enter ur password between quotes";
				con=DriverManager.getConnection(url,userid,password);
				
				String query="INSERT INTO EMP1(EMPNO,ENAME,JOB,SAL) VALUES(?,?,?,?)";
				psmt=con.prepareStatement(query);
				
				psmt.setInt(1,empno);
				psmt.setString(2,ename);
				psmt.setString(3,job);
				psmt.setDouble(4,sal);
				
				int rn=psmt.executeUpdate();
				
				if(rn>0)
				{
					System.out.println("Inserted");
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
		co.insData();
	}
}