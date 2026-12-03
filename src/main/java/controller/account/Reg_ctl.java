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
@WebServlet("/register")
public class Reg_ctl extends HttpServlet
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
		req.getRequestDispatcher("/WEB-INF/views/account/register.jsp").forward(req,res);
	}
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		req.setCharacterEncoding("UTF-8");
		res.setContentType("text/html;charset=UTF-8");
		String usr=req.getParameter("username");
		String pwd=req.getParameter("password");
		String cfm=req.getParameter("confirm_password");
		String fname=req.getParameter("fname");
		String email=req.getParameter("email");
		String phone=req.getParameter("phone");
		String addr=req.getParameter("addr");
		Acc_bean acc=new Acc_bean();
		acc.setUsername(usr);
		acc.setPassword(pwd);
		acc.setFname(fname);
		acc.setEmail(email);
		acc.setPhone(phone);
		acc.setAddr(addr);
		try
		{
			acc_bo.reg_acc(acc,cfm);
			res.sendRedirect(req.getContextPath()+"/login?reg=ok");
			return;
		}
		catch(Exception e)
		{
			req.setAttribute("err",e.getMessage());
			req.setAttribute("val_usr",usr==null?"":usr);
			req.setAttribute("val_fname",fname==null?"":fname);
			req.setAttribute("val_email",email==null?"":email);
			req.setAttribute("val_phone",phone==null?"":phone);
			req.setAttribute("val_addr",addr==null?"":addr);
		}
		req.getRequestDispatcher("/WEB-INF/views/account/register.jsp").forward(req,res);
	}
}