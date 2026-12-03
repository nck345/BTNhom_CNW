package model.dao.account;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.bean.account.Cat_bean;
import model.dao.shared.Db_con;
public class Cat_dao
{
	private Cat_bean map_row(ResultSet rs) throws Exception
	{
		return new Cat_bean(rs.getInt("id"),rs.getString("name"),rs.getString("type"),rs.getString("description"));
	}
	public List<Cat_bean> find_all(String kw,String type) throws Exception
	{
		List<Cat_bean> Cat_lst=new ArrayList<>();
		StringBuilder sb=new StringBuilder("SELECT id,name,type,description FROM categories WHERE 1=1");
		boolean has_kw=kw!=null&&!kw.trim().isEmpty();
		boolean has_tp=type!=null&&!type.trim().isEmpty();
		if(has_kw) sb.append(" AND (name LIKE ? OR description LIKE ?)");
		if(has_tp) sb.append(" AND type=?");
		sb.append(" ORDER BY id ASC");
		try(Connection con=Db_con.get_con();PreparedStatement ps=con.prepareStatement(sb.toString()))
		{
			int idx=1;
			if(has_kw)
			{
				String p="%"+kw.trim()+"%";
				ps.setString(idx++,p);
				ps.setString(idx++,p);
			}
			if(has_tp) ps.setString(idx,type.trim());
			try(ResultSet rs=ps.executeQuery())
			{
				while(rs.next()) Cat_lst.add(map_row(rs));
			}
		}
		return Cat_lst;
	}
	public Cat_bean get_by(int id) throws Exception
	{
		String sql="SELECT id,name,type,description FROM categories WHERE id=?";
		try(Connection con=Db_con.get_con();PreparedStatement ps=con.prepareStatement(sql))
		{
			ps.setInt(1,id);
			try(ResultSet rs=ps.executeQuery())
			{
				if(rs.next()) return map_row(rs);
			}
		}
		return null;
	}
	public boolean ins_cat(Cat_bean cat) throws Exception
	{
		String sql="INSERT INTO categories(name,type,description) VALUES(?,?,?)";
		try(Connection con=Db_con.get_con();PreparedStatement ps=con.prepareStatement(sql))
		{
			ps.setString(1,cat.getName());
			ps.setString(2,cat.getType());
			ps.setString(3,cat.getDes());
			return ps.executeUpdate()>0;
		}
	}
	public boolean upd_cat(Cat_bean cat) throws Exception
	{
		String sql="UPDATE categories SET name=?,type=?,description=? WHERE id=?";
		try(Connection con=Db_con.get_con();PreparedStatement ps=con.prepareStatement(sql))
		{
			ps.setString(1,cat.getName());
			ps.setString(2,cat.getType());
			ps.setString(3,cat.getDes());
			ps.setInt(4,cat.getId());
			return ps.executeUpdate()>0;
		}
	}
	public boolean has_ref(int id) throws Exception
	{
		String sql="SELECT (SELECT COUNT(*) FROM places WHERE cat_id=?)+(SELECT COUNT(*) FROM culture_posts WHERE cat_id=?)";
		try(Connection con=Db_con.get_con();PreparedStatement ps=con.prepareStatement(sql))
		{
			ps.setInt(1,id);
			ps.setInt(2,id);
			try(ResultSet rs=ps.executeQuery())
			{
				if(rs.next()) return rs.getInt(1)>0;
			}
		}
		return false;
	}
	public boolean del_cat(int id) throws Exception
	{
		String sql="DELETE FROM categories WHERE id=?";
		try(Connection con=Db_con.get_con();PreparedStatement ps=con.prepareStatement(sql))
		{
			ps.setInt(1,id);
			return ps.executeUpdate()>0;
		}
	}
}