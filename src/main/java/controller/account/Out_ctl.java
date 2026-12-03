package controller.account;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/logout")
public class Out_ctl extends HttpServlet
{
	private static final long serialVersionUID=1L;
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		HttpSession sess=req.getSession(false);
		if(sess!=null) sess.invalidate();
		res.sendRedirect(req.getContextPath()+"/home");
	}
}