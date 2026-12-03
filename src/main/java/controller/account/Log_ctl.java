package controller.account;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import controller.shared.Auth_chk;
import model.bean.account.Acc_bean;
import model.bo.account.Acc_bo;
@WebServlet("/login")
public class Log_ctl extends HttpServlet
{
	private static final long serialVersionUID=1L;
	private Acc_bo acc_bo=new Acc_bo();
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		req.setCharacterEncoding("UTF-8");
		res.setContentType("text/html;charset=UTF-8");
		if(Auth_chk.cur_usr(req)!=null)
		{
			res.sendRedirect(req.getContextPath()+"/home");
			return;
		}
		if("auth".equals(req.getParameter("err"))) req.setAttribute("err","Vui lòng đăng nhập để tiếp tục");
		req.getRequestDispatcher("/WEB-INF/views/account/login.jsp").forward(req,res);
	}
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		req.setCharacterEncoding("UTF-8");
		res.setContentType("text/html;charset=UTF-8");
		String usr=req.getParameter("username");
		String pwd=req.getParameter("password");
		try
		{
			Acc_bean acc=acc_bo.chk_log(usr,pwd);
			HttpSession sess=req.getSession();
			sess.setAttribute("usr",acc);
			res.sendRedirect(req.getContextPath()+"/home");
			return;
		}
		catch(Exception e)
		{
			req.setAttribute("err",e.getMessage());
			req.setAttribute("val_usr",usr==null?"":usr);
		}
		req.getRequestDispatcher("/WEB-INF/views/account/login.jsp").forward(req,res);
	}
}