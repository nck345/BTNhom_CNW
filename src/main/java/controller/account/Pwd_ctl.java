package controller.account;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import controller.shared.Auth_chk;
import model.bean.account.Acc_bean;
import model.bo.account.Acc_bo;
@WebServlet("/password")
public class Pwd_ctl extends HttpServlet
{
	private static final long serialVersionUID=1L;
	private Acc_bo acc_bo=new Acc_bo();
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		req.setCharacterEncoding("UTF-8");
		res.setContentType("text/html;charset=UTF-8");
		if(!Auth_chk.req_usr(req,res)) return;
		req.getRequestDispatcher("/WEB-INF/views/account/password.jsp").forward(req,res);
	}
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		req.setCharacterEncoding("UTF-8");
		res.setContentType("text/html;charset=UTF-8");
		if(!Auth_chk.req_usr(req,res)) return;
		Acc_bean cur=Auth_chk.cur_usr(req);
		String old_p=req.getParameter("old_password");
		String new_p=req.getParameter("new_password");
		String cfm_p=req.getParameter("confirm_password");
		try
		{
			acc_bo.upd_pwd(cur.getId(),old_p,new_p,cfm_p);
			cur.setPassword(new_p);
			req.getSession().setAttribute("usr",cur);
			req.setAttribute("ok","Đổi mật khẩu thành công");
		}
		catch(Exception e)
		{
			req.setAttribute("err",e.getMessage());
		}
		req.getRequestDispatcher("/WEB-INF/views/account/password.jsp").forward(req,res);
	}
}