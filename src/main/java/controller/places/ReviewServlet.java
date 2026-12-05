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
import model.bean.places.Review;
import model.bo.places.PlaceBO;
import model.bo.places.ReviewBO;

@WebServlet("/review")
public class ReviewServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private PlaceBO placeBO = new PlaceBO();
	private ReviewBO reviewBO = new ReviewBO();

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		if (!Auth_chk.req_usr(request, response)) {
			return;
		}
		Acc_bean acc = Auth_chk.cur_usr(request);

		String action = request.getParameter("action");
		Integer placeId = toInt(request.getParameter("placeId"));
		Integer reviewId = toInt(request.getParameter("reviewId"));
		if (placeId == null) {
			response.sendError(HttpServletResponse.SC_BAD_REQUEST);
			return;
		}

		boolean ok = false;
		if ("add".equals(action)) {
			Review review = new Review();
			review.setPlace_id(placeId);
			if (readForm(request, review) && placeBO.getById(null, placeId) != null) {
				ok = reviewBO.insert(acc, review);
			}
		} else if ("update".equals(action) && reviewId != null) {
			Review review = new Review();
			if (readForm(request, review)) {
				ok = reviewBO.update(acc, reviewId, review);
			}
		} else if ("delete".equals(action) && reviewId != null) {
			ok = reviewBO.delete(acc, reviewId);
		}

		HttpSession session = request.getSession();
		if (ok) {
			session.setAttribute("msg_ok", "Thao tác thành công");
		} else {
			session.setAttribute("msg_err", "Thao tác thất bại, hãy kiểm tra dữ liệu");
		}
		response.sendRedirect(request.getContextPath() + "/places/detail?id=" + placeId);
	}

	// so sao tu 1 den 5, noi dung khong rong
	private boolean readForm(HttpServletRequest request, Review review) {
		Integer rate = toInt(request.getParameter("rate"));
		String content = request.getParameter("content");
		if (rate == null || rate < 1 || rate > 5 || content == null || content.trim().isEmpty()) {
			return false;
		}
		review.setRate(rate);
		review.setContent(content.trim());
		return true;
	}

	private Integer toInt(String value) {
		if (value == null || value.trim().isEmpty()) {
			return null;
		}
		try {
			return Integer.parseInt(value.trim());
		} catch (NumberFormatException e) {
			return null;
		}
	}
}
