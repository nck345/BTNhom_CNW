package model.bo.account;
import java.util.List;
import model.bean.account.Home_bean;
import model.dao.account.Home_dao;
public class Home_bo
{
	private Home_dao dao=new Home_dao();
	public List<Home_bean> get_feat() throws Exception
	{
		return dao.get_feat();
	}
	public List<Home_bean> srch_all(String kw,int cat_id) throws Exception
	{
		return dao.srch_all(kw,cat_id);
	}
}