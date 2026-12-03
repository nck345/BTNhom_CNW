package model.dao.account;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.bean.account.Acc_bean;
import model.dao.shared.Db_con;
public class Acc_dao
{
	private Acc_bean map_row(ResultSet rs) throws Exception
	{
		return new Acc_bean(rs.getInt("id"),rs.getString("username"),rs.getString("password"),rs.getString("full_name"),rs.getString("email"),rs.getString("phone"),rs.getString("address"),rs.getString("role"),rs.getInt("status"));
	}
	public Acc_bean chk_log(String usr,String pwd) throws Exception
	{
		String sql="SELECT id,username,password,full_name,email,phone,address,role,status FROM users WHERE username=? AND password=?";
		try(Connection con=Db_con.get_con();PreparedStatement ps=con.prepareStatement(sql))
		{
			ps.setString(1,usr);
			ps.setString(2,pwd);
			try(ResultSet rs=ps.executeQuery())
			{
				if(rs.next()) return map_row(rs);
			}
		}
		return null;
	}
	public boolean chk_usr(String usr) throws Exception
	{
		String sql="SELECT COUNT(*) FROM users WHERE username=?";
		try(Connection con=Db_con.get_con();PreparedStatement ps=con.prepareStatement(sql))
		{
			ps.setString(1,usr);
			try(ResultSet rs=ps.executeQuery())
			{
				if(rs.next()) return rs.getInt(1)>0;
			}
		}
		return false;
	}
	public boolean reg_acc(Acc_bean acc) throws Exception
	{
		String sql="INSERT INTO users(username,password,full_name,email,phone,address,role,status) VALUES(?,?,?,?,?,?,?,?)";
		try(Connection con=Db_con.get_con();PreparedStatement ps=con.prepareStatement(sql))
		{
			ps.setString(1,acc.getUsername());
			ps.setString(2,acc.getPassword());
			ps.setString(3,acc.getFname());
			ps.setString(4,acc.getEmail());
			ps.setString(5,acc.getPhone());
			ps.setString(6,acc.getAddr());
			ps.setString(7,acc.getRole());
			ps.setInt(8,acc.getStatus());
			return ps.executeUpdate()>0;
		}
	}
	public Acc_bean get_by(int id) throws Exception
	{
		String sql="SELECT id,username,password,full_name,email,phone,address,role,status FROM users WHERE id=?";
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
	public boolean upd_prof(Acc_bean acc) throws Exception
	{
		String sql="UPDATE users SET full_name=?,email=?,phone=?,address=? WHERE id=?";
		try(Connection con=Db_con.get_con();PreparedStatement ps=con.prepareStatement(sql))
		{
			ps.setString(1,acc.getFname());
			ps.setString(2,acc.getEmail());
			ps.setString(3,acc.getPhone());
			ps.setString(4,acc.getAddr());
			ps.setInt(5,acc.getId());
			return ps.executeUpdate()>0;
		}
	}
	public boolean upd_pwd(int id,String pwd) throws Exception
	{
		String sql="UPDATE users SET password=? WHERE id=?";
		try(Connection con=Db_con.get_con();PreparedStatement ps=con.prepareStatement(sql))
		{
			ps.setString(1,pwd);
			ps.setInt(2,id);
			return ps.executeUpdate()>0;
		}
	}
	public List<Acc_bean> find_all(String kw,String role) throws Exception
	{
		List<Acc_bean> Usr_lst=new ArrayList<>();
		StringBuilder sb=new StringBuilder("SELECT id,username,password,full_name,email,phone,address,role,status FROM users WHERE 1=1");
		boolean has_kw=kw!=null&&!kw.trim().isEmpty();
		boolean has_rl=role!=null&&!role.trim().isEmpty();
		if(has_kw) sb.append(" AND (username LIKE ? OR full_name LIKE ? OR email LIKE ?)");
		if(has_rl) sb.append(" AND role=?");
		sb.append(" ORDER BY id ASC");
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
			if(has_rl) ps.setString(idx,role.trim());
			try(ResultSet rs=ps.executeQuery())
			{
				while(rs.next()) Usr_lst.add(map_row(rs));
			}
		}
		return Usr_lst;
	}
	public boolean upd_adm(int id,String role,int status) throws Exception
	{
		String sql="UPDATE users SET role=?,status=? WHERE id=?";
		try(Connection con=Db_con.get_con();PreparedStatement ps=con.prepareStatement(sql))
		{
			ps.setString(1,role);
			ps.setInt(2,status);
			ps.setInt(3,id);
			return ps.executeUpdate()>0;
		}
	}
}