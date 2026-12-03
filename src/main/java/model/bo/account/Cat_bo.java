package model.bo.account;
import java.util.List;
import model.bean.account.Cat_bean;
import model.dao.account.Cat_dao;
public class Cat_bo
{
	private Cat_dao dao=new Cat_dao();
	public List<Cat_bean> find_all(String kw,String type) throws Exception
	{
		return dao.find_all(kw,type);
	}
	public Cat_bean get_by(int id) throws Exception
	{
		if(id<=0) return null;
		return dao.get_by(id);
	}
	public boolean ins_cat(Cat_bean cat) throws Exception
	{
		if(cat==null||cat.getName()==null||cat.getName().trim().isEmpty()) throw new Exception("Tên danh mục không được để trống");
		if(!"place".equals(cat.getType())&&!"culture".equals(cat.getType())) throw new Exception("Loại danh mục không hợp lệ");
		cat.setName(cat.getName().trim());
		cat.setDes(cat.getDes()==null?"":cat.getDes().trim());
		return dao.ins_cat(cat);
	}
	public boolean upd_cat(Cat_bean cat) throws Exception
	{
		if(cat==null||cat.getId()<=0) throw new Exception("Mã danh mục không hợp lệ");
		if(cat.getName()==null||cat.getName().trim().isEmpty()) throw new Exception("Tên danh mục không được để trống");
		if(!"place".equals(cat.getType())&&!"culture".equals(cat.getType())) throw new Exception("Loại danh mục không hợp lệ");
		cat.setName(cat.getName().trim());
		cat.setDes(cat.getDes()==null?"":cat.getDes().trim());
		return dao.upd_cat(cat);
	}
	public boolean del_cat(int id) throws Exception
	{
		if(id<=0) throw new Exception("Mã danh mục không hợp lệ");
		if(dao.has_ref(id)) throw new Exception("Danh mục đang có bài viết sử dụng nên không thể xóa");
		return dao.del_cat(id);
	}
}