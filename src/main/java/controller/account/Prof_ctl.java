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
@WebServlet("/profile")
public class Prof_ctl extends HttpServlet
{
	private static final long serialVersionUID=1L;
	private Acc_bo acc_bo=new Acc_bo();
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		req.setCharacterEncoding("UTF-8");
		res.setContentType("text/html;charset=UTF-8");
		if(!Auth_chk.req_usr(req,res)) return;
		Acc_bean cur=Auth_chk.cur_usr(req);
		try
		{
			Acc_bean acc=acc_bo.get_by(cur.getId());
			if(acc!=null)
			{
				req.getSession().setAttribute("usr",acc);
				req.setAttribute("acc",acc);
			}
		}
		catch(Exception e)
		{
			req.setAttribute("err",e.getMessage());
		}
		req.getRequestDispatcher("/WEB-INF/views/account/profile.jsp").forward(req,res);
	}
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		req.setCharacterEncoding("UTF-8");
		res.setContentType("text/html;charset=UTF-8");
		if(!Auth_chk.req_usr(req,res)) return;
		HttpSession sess=req.getSession();
		Acc_bean cur=Auth_chk.cur_usr(req);
		Acc_bean acc=new Acc_bean();
		acc.setId(cur.getId());
		acc.setUsername(cur.getUsername());
		acc.setPassword(cur.getPassword());
		acc.setRole(cur.getRole());
		acc.setStatus(cur.getStatus());
		acc.setFname(req.getParameter("fname"));
		acc.setEmail(req.getParameter("email"));
		acc.setPhone(req.getParameter("phone"));
		acc.setAddr(req.getParameter("addr"));
		try
		{
			acc_bo.upd_prof(acc);
			Acc_bean fresh=acc_bo.get_by(cur.getId());
			sess.setAttribute("usr",fresh);
			req.setAttribute("acc",fresh);
			req.setAttribute("ok","Cập nhật thông tin cá nhân thành công");
		}
		catch(Exception e)
		{
			req.setAttribute("acc",acc);
			req.setAttribute("err",e.getMessage());
		}
		req.getRequestDispatcher("/WEB-INF/views/account/profile.jsp").forward(req,res);
	}
}