import java.sql.*;
import java.io.*;
class ConOra
{
		Connection con;
		Statement stmt;
		ResultSet rs;
		public void insData()
		 {
			 BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
			//DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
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
				String password=""; // enter ur password between quotes
				con=DriverManager.getConnection(url,userid,password);
				stmt=con.createStatement();
				String query="INSERT INTO EMP1(EMPNO,ENAME,JOB,SAL) VALUES('"+empno+"','"+ename+"','"+job+"','"+sal+"')";
				int rn=stmt.executeUpdate(query);
				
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