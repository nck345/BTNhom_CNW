package controller.account;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import controller.shared.Auth_chk;
import model.bean.account.Cat_bean;
import model.bo.account.Cat_bo;
@WebServlet("/admin/categories")
public class Adm_cat_ctl extends HttpServlet
{
	private static final long serialVersionUID=1L;
	private Cat_bo cat_bo=new Cat_bo();
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		req.setCharacterEncoding("UTF-8");
		res.setContentType("text/html;charset=UTF-8");
		if(!Auth_chk.req_adm(req,res)) return;
		HttpSession sess=req.getSession();
		Object m_ok=sess.getAttribute("msg_ok");
		Object m_err=sess.getAttribute("msg_err");
		if(m_ok!=null)
		{
			req.setAttribute("ok",m_ok);
			sess.removeAttribute("msg_ok");
		}
		if(m_err!=null)
		{
			req.setAttribute("err",m_err);
			sess.removeAttribute("msg_err");
		}
		String kw=req.getParameter("kw");
		String type=req.getParameter("type");
		String edit_str=req.getParameter("edit");
		try
		{
			List<Cat_bean> Cat_lst=cat_bo.find_all(kw,type);
			req.setAttribute("cat_lst",Cat_lst);
			if(edit_str!=null&&!edit_str.trim().isEmpty())
			{
				int eid=Integer.parseInt(edit_str.trim());
				req.setAttribute("edit_cat",cat_bo.get_by(eid));
			}
		}
		catch(Exception e)
		{
			req.setAttribute("err",e.getMessage());
		}
		req.setAttribute("kw",kw==null?"":kw.trim());
		req.setAttribute("type",type==null?"":type.trim());
		req.setAttribute("adm_tab","categories");
		req.getRequestDispatcher("/WEB-INF/views/account/admin_categories.jsp").forward(req,res);
	}
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		req.setCharacterEncoding("UTF-8");
		res.setContentType("text/html;charset=UTF-8");
		if(!Auth_chk.req_adm(req,res)) return;
		HttpSession sess=req.getSession();
		String act=req.getParameter("act");
		try
		{
			if("add".equals(act))
			{
				Cat_bean cat=new Cat_bean(0,req.getParameter("name"),req.getParameter("type"),req.getParameter("des"));
				cat_bo.ins_cat(cat);
				sess.setAttribute("msg_ok","Đã thêm danh mục mới");
			}
			else if("upd".equals(act))
			{
				int id=Integer.parseInt(req.getParameter("id"));
				Cat_bean cat=new Cat_bean(id,req.getParameter("name"),req.getParameter("type"),req.getParameter("des"));
				cat_bo.upd_cat(cat);
				sess.setAttribute("msg_ok","Đã cập nhật danh mục");
			}
			else if("del".equals(act))
			{
				int id=Integer.parseInt(req.getParameter("id"));
				cat_bo.del_cat(id);
				sess.setAttribute("msg_ok","Đã xóa danh mục");
			}
		}
		catch(Exception e)
		{
			sess.setAttribute("msg_err",e.getMessage());
		}
		res.sendRedirect(req.getContextPath()+"/admin/categories");
	}
}