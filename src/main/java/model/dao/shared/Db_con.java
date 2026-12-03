package model.dao.shared;
import java.sql.Connection;
import java.sql.DriverManager;
public class Db_con
{
	public static Connection get_con() throws Exception
	{
		String url="jdbc:mysql://localhost:3306/hoian_db?useUnicode=true&characterEncoding=UTF-8&useSSL=false&allowPublicKeyRetrieval=true";
		String usr="root";
		String pwd="";
		Class.forName("com.mysql.cj.jdbc.Driver");
		return DriverManager.getConnection(url,usr,pwd);
	}
}