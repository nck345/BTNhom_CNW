package controller.culture;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.shared.Auth_chk;
import model.bean.account.Acc_bean;
import model.bo.culture.FavoriteBO;

/**
 * Servlet quản lý danh sách địa điểm yêu thích của thành viên (chặn guest).
 */
@WebServlet("/culture/favorites")
public class FavoriteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private final FavoriteBO favoriteBO = new FavoriteBO();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");

		if (!Auth_chk.req_usr(request, response)) {
			return;
		}
		Acc_bean acc = Auth_chk.cur_usr(request);
		CultureHelper.moveFlash(request);

		try {
			request.setAttribute("favorites", favoriteBO.getByUser(acc));
			request.setAttribute("unsavedPlaces", favoriteBO.getUnsavedPlaces(acc));
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("err", "Không thể tải danh sách địa điểm yêu thích.");
		}

		request.setAttribute("nav_act", "fav");
		request.getRequestDispatcher("/WEB-INF/views/culture/FavoriteList.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		if (!Auth_chk.req_usr(request, response)) {
			return;
		}

		Acc_bean acc = Auth_chk.cur_usr(request);
		String action = CultureHelper.text(request, "action");
		Integer placeId = CultureHelper.parseInt(request.getParameter("placeId"));

		String err;
		try {
			if (placeId == null || placeId <= 0) {
				err = "Mã địa điểm không hợp lệ.";
			} else if ("add".equals(action)) {
				err = favoriteBO.add(acc, placeId);
				if (err == null) {
					CultureHelper.setFlash(request, true, "Đã lưu địa điểm vào danh sách yêu thích.");
				}
			} else if ("remove".equals(action)) {
				err = favoriteBO.remove(acc, placeId);
				if (err == null) {
					CultureHelper.setFlash(request, true, "Đã bỏ lưu địa điểm khỏi danh sách yêu thích.");
				}
			} else {
				err = "Thao tác không hợp lệ.";
			}
		} catch (Exception e) {
			e.printStackTrace();
			err = "Có lỗi xảy ra khi cập nhật danh sách yêu thích.";
		}

		if (err != null) {
			CultureHelper.setFlash(request, false, err);
		}

		String redirect = CultureHelper.text(request, "redirect");
		if (!redirect.startsWith("/") || redirect.startsWith("//")) {
			redirect = "/culture/favorites";
		}
		response.sendRedirect(request.getContextPath() + redirect);
	}
}
