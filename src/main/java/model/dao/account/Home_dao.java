package model.dao.account;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.bean.account.Home_bean;
import model.dao.shared.Db_con;
public class Home_dao
{
	private Home_bean map_row(ResultSet rs) throws Exception
	{
		return new Home_bean(rs.getInt("id"),rs.getString("title"),rs.getString("summary"),rs.getString("address"),rs.getString("image"),rs.getString("cat_name"),rs.getString("kind"));
	}
	public List<Home_bean> get_feat() throws Exception
	{
		List<Home_bean> Res_lst=new ArrayList<>();
		String sql="SELECT p.id,p.title,p.summary,p.address,p.image,c.name AS cat_name,'place' AS kind FROM places p JOIN categories c ON p.cat_id=c.id WHERE p.status=1 AND p.is_featured=1 UNION ALL SELECT u.id,u.title,u.summary,u.address,u.image,c.name AS cat_name,'culture' AS kind FROM culture_posts u JOIN categories c ON u.cat_id=c.id WHERE u.status=1 AND u.is_featured=1 LIMIT 6";
		try(Connection con=Db_con.get_con();PreparedStatement ps=con.prepareStatement(sql);ResultSet rs=ps.executeQuery())
		{
			while(rs.next()) Res_lst.add(map_row(rs));
		}
		return Res_lst;
	}
	public List<Home_bean> srch_all(String kw,int cat_id) throws Exception
	{
		List<Home_bean> Res_lst=new ArrayList<>();
		StringBuilder sb=new StringBuilder("SELECT * FROM (SELECT p.id,p.title,p.summary,p.address,p.image,p.cat_id,c.name AS cat_name,'place' AS kind FROM places p JOIN categories c ON p.cat_id=c.id WHERE p.status=1 UNION ALL SELECT u.id,u.title,u.summary,u.address,u.image,u.cat_id,c.name AS cat_name,'culture' AS kind FROM culture_posts u JOIN categories c ON u.cat_id=c.id WHERE u.status=1) t WHERE 1=1");
		boolean has_kw=kw!=null&&!kw.trim().isEmpty();
		if(has_kw) sb.append(" AND (t.title LIKE ? OR t.summary LIKE ? OR t.address LIKE ?)");
		if(cat_id>0) sb.append(" AND t.cat_id=?");
		sb.append(" ORDER BY t.kind ASC,t.id DESC");
		try(Connection con=Db_con.get_con();PreparedStatement ps=con.prepareStatement(sb.toString()))
		{
			int idx=1;
			if(has_kw)
			{
				String p="%"+kw.trim()+"%";
				ps.setString(idx++,p);
				ps.setString(idx++,p);
				ps.setString(idx++,p);
			}
			if(cat_id>0) ps.setInt(idx,cat_id);
			try(ResultSet rs=ps.executeQuery())
			{
				while(rs.next()) Res_lst.add(map_row(rs));
			}
		}
		return Res_lst;
	}
}