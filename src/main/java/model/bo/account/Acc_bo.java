package model.bo.account;
import java.util.List;
import model.bean.account.Acc_bean;
import model.dao.account.Acc_dao;
public class Acc_bo
{
	private Acc_dao dao=new Acc_dao();
	public Acc_bean chk_log(String usr,String pwd) throws Exception
	{
		if(usr==null||usr.trim().isEmpty()||pwd==null||pwd.trim().isEmpty()) throw new Exception("Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu");
		Acc_bean acc=dao.chk_log(usr.trim(),pwd);
		if(acc==null) throw new Exception("Tên đăng nhập hoặc mật khẩu không đúng");
		if(acc.getStatus()!=1) throw new Exception("Tài khoản của bạn hiện đang bị khóa");
		return acc;
	}
	public boolean reg_acc(Acc_bean acc,String cfm) throws Exception
	{
		if(acc==null) throw new Exception("Dữ liệu đăng ký không hợp lệ");
		if(acc.getUsername()==null||acc.getUsername().trim().isEmpty()) throw new Exception("Tên đăng nhập không được để trống");
		if(acc.getPassword()==null||acc.getPassword().isEmpty()) throw new Exception("Mật khẩu không được để trống");
		if(cfm==null||!acc.getPassword().equals(cfm)) throw new Exception("Mật khẩu xác nhận không khớp");
		if(acc.getFname()==null||acc.getFname().trim().isEmpty()) throw new Exception("Họ và tên không được để trống");
		if(acc.getEmail()==null||acc.getEmail().trim().isEmpty()) throw new Exception("Email không được để trống");
		acc.setUsername(acc.getUsername().trim());
		acc.setFname(acc.getFname().trim());
		acc.setEmail(acc.getEmail().trim());
		acc.setPhone(acc.getPhone()==null?"":acc.getPhone().trim());
		acc.setAddr(acc.getAddr()==null?"":acc.getAddr().trim());
		acc.setRole("user");
		acc.setStatus(1);
		if(dao.chk_usr(acc.getUsername())) throw new Exception("Tên đăng nhập đã tồn tại");
		return dao.reg_acc(acc);
	}
	public Acc_bean get_by(int id) throws Exception
	{
		if(id<=0) return null;
		return dao.get_by(id);
	}
	public boolean upd_prof(Acc_bean acc) throws Exception
	{
		if(acc==null||acc.getId()<=0) throw new Exception("Tài khoản không hợp lệ");
		if(acc.getFname()==null||acc.getFname().trim().isEmpty()) throw new Exception("Họ và tên không được để trống");
		if(acc.getEmail()==null||acc.getEmail().trim().isEmpty()) throw new Exception("Email không được để trống");
		acc.setFname(acc.getFname().trim());
		acc.setEmail(acc.getEmail().trim());
		acc.setPhone(acc.getPhone()==null?"":acc.getPhone().trim());
		acc.setAddr(acc.getAddr()==null?"":acc.getAddr().trim());
		return dao.upd_prof(acc);
	}
	public boolean upd_pwd(int id,String old_p,String new_p,String cfm_p) throws Exception
	{
		Acc_bean acc=dao.get_by(id);
		if(acc==null) throw new Exception("Không tìm thấy tài khoản");
		if(old_p==null||!acc.getPassword().equals(old_p)) throw new Exception("Mật khẩu hiện tại không đúng");
		if(new_p==null||new_p.isEmpty()) throw new Exception("Mật khẩu mới không được để trống");
		if(cfm_p==null||!new_p.equals(cfm_p)) throw new Exception("Mật khẩu xác nhận không khớp");
		return dao.upd_pwd(id,new_p);
	}
	public List<Acc_bean> find_all(String kw,String role) throws Exception
	{
		return dao.find_all(kw,role);
	}
	public boolean set_stat(int cur_id,int tar_id,int status) throws Exception
	{
		if(cur_id==tar_id&&status==0) throw new Exception("Không thể tự khóa tài khoản đang đăng nhập");
		Acc_bean tar=dao.get_by(tar_id);
		if(tar==null) throw new Exception("Không tìm thấy tài khoản");
		return dao.upd_adm(tar_id,tar.getRole(),status==1?1:0);
	}
	public boolean set_role(int cur_id,int tar_id,String role) throws Exception
	{
		if(!"user".equals(role)&&!"admin".equals(role)) throw new Exception("Vai trò không hợp lệ");
		if(cur_id==tar_id&&!"admin".equals(role)) throw new Exception("Không thể tự hạ quyền của chính mình");
		Acc_bean tar=dao.get_by(tar_id);
		if(tar==null) throw new Exception("Không tìm thấy tài khoản");
		return dao.upd_adm(tar_id,role,tar.getStatus());
	}
}