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
import model.bean.account.Acc_bean;
import model.bo.account.Acc_bo;
@WebServlet("/admin/users")
public class Adm_usr_ctl extends HttpServlet
{
	private static final long serialVersionUID=1L;
	private Acc_bo acc_bo=new Acc_bo();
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
		String role=req.getParameter("role");
		try
		{
			List<Acc_bean> Usr_lst=acc_bo.find_all(kw,role);
			req.setAttribute("usr_lst",Usr_lst);
		}
		catch(Exception e)
		{
			req.setAttribute("err",e.getMessage());
		}
		req.setAttribute("kw",kw==null?"":kw.trim());
		req.setAttribute("role",role==null?"":role.trim());
		req.setAttribute("adm_tab","users");
		req.getRequestDispatcher("/WEB-INF/views/account/admin_users.jsp").forward(req,res);
	}
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		req.setCharacterEncoding("UTF-8");
		res.setContentType("text/html;charset=UTF-8");
		if(!Auth_chk.req_adm(req,res)) return;
		HttpSession sess=req.getSession();
		Acc_bean cur=Auth_chk.cur_usr(req);
		String act=req.getParameter("act");
		try
		{
			int id=Integer.parseInt(req.getParameter("id"));
			if("status".equals(act))
			{
				int st=Integer.parseInt(req.getParameter("status"));
				acc_bo.set_stat(cur.getId(),id,st);
				sess.setAttribute("msg_ok",st==1?"Đã mở khóa tài khoản":"Đã khóa tài khoản");
			}
			else if("role".equals(act))
			{
				String rl=req.getParameter("role");
				acc_bo.set_role(cur.getId(),id,rl);
				sess.setAttribute("msg_ok","Đã cập nhật vai trò tài khoản");
			}
		}
		catch(Exception e)
		{
			sess.setAttribute("msg_err",e.getMessage());
		}
		res.sendRedirect(req.getContextPath()+"/admin/users");
	}
}