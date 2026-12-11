package controller.culture;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.shared.Auth_chk;
import model.bean.account.Acc_bean;
import model.bo.culture.ContactBO;

/**
 * Servlet quản trị viên xem, đánh dấu đã xử lý hoặc xóa góp ý liên hệ.
 */
@WebServlet("/admin/contacts")
public class AdminContactServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private final ContactBO contactBO = new ContactBO();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");

		if (!Auth_chk.req_adm(request, response)) {
			return;
		}
		Acc_bean acc = Auth_chk.cur_usr(request);
		CultureHelper.moveFlash(request);

		String keyword = CultureHelper.text(request, "keyword");
		Integer status = CultureHelper.parseInt(request.getParameter("status"));
		if (status != null && status != 0 && status != 1) {
			status = null;
		}

		try {
			request.setAttribute("contacts", contactBO.findAll(acc, keyword, status));
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("err", "Không thể tải danh sách góp ý liên hệ.");
		}

		request.setAttribute("keyword", keyword);
		request.setAttribute("statusFilter", status);
		request.setAttribute("adm_tab", "contacts");
		request.getRequestDispatcher("/WEB-INF/views/culture/AdminContactList.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		if (!Auth_chk.req_adm(request, response)) {
			return;
		}
		Acc_bean acc = Auth_chk.cur_usr(request);
		String action = CultureHelper.text(request, "action");
		Integer id = CultureHelper.parseInt(request.getParameter("id"));

		try {
			if (id == null || id <= 0) {
				CultureHelper.setFlash(request, false, "Mã góp ý không hợp lệ.");
			} else if ("resolve".equals(action)) {
				boolean ok = contactBO.updateStatus(acc, id, 1);
				CultureHelper.setFlash(request, ok,
						ok ? "Đã đánh dấu góp ý đã xử lý." : "Không thể cập nhật trạng thái góp ý.");
			} else if ("reopen".equals(action)) {
				boolean ok = contactBO.updateStatus(acc, id, 0);
				CultureHelper.setFlash(request, ok,
						ok ? "Đã chuyển góp ý về trạng thái chờ xử lý." : "Không thể cập nhật trạng thái góp ý.");
			} else if ("delete".equals(action)) {
				boolean ok = contactBO.delete(acc, id);
				CultureHelper.setFlash(request, ok,
						ok ? "Đã xóa góp ý thành công." : "Không thể xóa góp ý.");
			} else {
				CultureHelper.setFlash(request, false, "Thao tác không hợp lệ.");
			}
		} catch (Exception e) {
			e.printStackTrace();
			CultureHelper.setFlash(request, false, "Có lỗi xảy ra khi xử lý góp ý.");
		}

		response.sendRedirect(request.getContextPath() + "/admin/contacts");
	}
}
