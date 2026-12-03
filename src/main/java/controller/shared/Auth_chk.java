package controller.shared;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.bean.account.Acc_bean;
public class Auth_chk
{
	public static Acc_bean cur_usr(HttpServletRequest req)
	{
		HttpSession sess=req.getSession(false);
		if(sess==null) return null;
		Object obj=sess.getAttribute("usr");
		if(obj instanceof Acc_bean) return (Acc_bean)obj;
		return null;
	}
	public static String get_role(HttpServletRequest req)
	{
		Acc_bean acc=cur_usr(req);
		if(acc==null) return "guest";
		return acc.getRole();
	}
	public static boolean req_usr(HttpServletRequest req,HttpServletResponse res) throws IOException
	{
		if(cur_usr(req)==null)
		{
			res.sendRedirect(req.getContextPath()+"/login?err=auth");
			return false;
		}
		return true;
	}
	public static boolean req_adm(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		Acc_bean acc=cur_usr(req);
		if(acc==null)
		{
			res.sendRedirect(req.getContextPath()+"/login?err=auth");
			return false;
		}
		if(!"admin".equals(acc.getRole()))
		{
			res.setStatus(HttpServletResponse.SC_FORBIDDEN);
			req.getRequestDispatcher("/WEB-INF/views/shared/403.jsp").forward(req,res);
			return false;
		}
		return true;
	}
}