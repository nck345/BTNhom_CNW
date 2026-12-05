package controller.places;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import controller.shared.Auth_chk;
import model.bean.account.Acc_bean;
import model.bo.places.ReviewBO;

@WebServlet("/admin/comments")
public class AdminReviewServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private ReviewBO reviewBO = new ReviewBO();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		if (!Auth_chk.req_adm(request, response)) {
			return;
		}
		Acc_bean acc = Auth_chk.cur_usr(request);

		HttpSession session = request.getSession();
		request.setAttribute("ok", session.getAttribute("msg_ok"));
		request.setAttribute("err", session.getAttribute("msg_err"));
		session.removeAttribute("msg_ok");
		session.removeAttribute("msg_err");

		request.setAttribute("reviews", reviewBO.getAll(acc));
		request.setAttribute("adm_tab", "reviews");
		request.getRequestDispatcher("/WEB-INF/views/places/AdminReviewList.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		if (!Auth_chk.req_adm(request, response)) {
			return;
		}
		Acc_bean acc = Auth_chk.cur_usr(request);

		String action = request.getParameter("action");
		boolean ok = false;
		try {
			int id = Integer.parseInt(request.getParameter("id"));
			if ("hide".equals(action)) {
				ok = reviewBO.setStatus(acc, id, false);
			} else if ("show".equals(action)) {
				ok = reviewBO.setStatus(acc, id, true);
			}
		} catch (NumberFormatException e) {
			ok = false;
		}

		HttpSession session = request.getSession();
		if (ok) {
			session.setAttribute("msg_ok", "Đã cập nhật bình luận");
		} else {
			session.setAttribute("msg_err", "Không cập nhật được bình luận");
		}
		response.sendRedirect(request.getContextPath() + "/admin/comments");
	}
}
