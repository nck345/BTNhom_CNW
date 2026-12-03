package controller.account;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.bean.account.Cat_bean;
import model.bean.account.Home_bean;
import model.bo.account.Cat_bo;
import model.bo.account.Home_bo;
@WebServlet("/home")
public class Home_ctl extends HttpServlet
{
	private static final long serialVersionUID=1L;
	private Home_bo home_bo=new Home_bo();
	private Cat_bo cat_bo=new Cat_bo();
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		req.setCharacterEncoding("UTF-8");
		res.setContentType("text/html;charset=UTF-8");
		String kw=req.getParameter("kw");
		String cat_str=req.getParameter("cat");
		int cat_id=0;
		try
		{
			if(cat_str!=null&&!cat_str.trim().isEmpty()) cat_id=Integer.parseInt(cat_str.trim());
		}
		catch(NumberFormatException e)
		{
			cat_id=0;
		}
		boolean is_srch=(kw!=null&&!kw.trim().isEmpty())||cat_id>0;
		try
		{
			List<Cat_bean> Cat_lst=cat_bo.find_all(null,null);
			List<Home_bean> Item_lst=is_srch?home_bo.srch_all(kw,cat_id):home_bo.get_feat();
			req.setAttribute("cat_lst",Cat_lst);
			req.setAttribute("item_lst",Item_lst);
		}
		catch(Exception e)
		{
			req.setAttribute("err",e.getMessage());
		}
		req.setAttribute("kw",kw==null?"":kw.trim());
		req.setAttribute("cat_id",cat_id);
		req.setAttribute("is_srch",is_srch);
		req.setAttribute("nav_act","home");
		req.getRequestDispatcher("/WEB-INF/views/account/home.jsp").forward(req,res);
	}
}