package controller.culture;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.shared.Auth_chk;
import model.bean.account.Acc_bean;
import model.bean.culture.CulturePost;
import model.bo.account.Cat_bo;
import model.bo.culture.CulturePostBO;

/**
 * Servlet quản trị viên thêm, sửa, ẩn/hiện và xóa bài viết văn hóa, làng nghề, ẩm thực.
 */
@WebServlet("/admin/culture")
public class AdminCultureServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private final CulturePostBO cultureBO = new CulturePostBO();
	private final Cat_bo catBO = new Cat_bo();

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
		Integer catId = CultureHelper.parseInt(request.getParameter("catId"));
		Integer editId = CultureHelper.parseInt(request.getParameter("edit"));

		try {
			request.setAttribute("categories", catBO.find_all(null, "culture"));
			if (editId != null && editId > 0) {
				request.setAttribute("editPost", cultureBO.getById(acc, editId));
			}
			request.setAttribute("posts", cultureBO.findAll(acc, keyword, catId));
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("err", "Không thể tải dữ liệu bài viết văn hóa.");
		}

		request.setAttribute("keyword", keyword);
		request.setAttribute("catId", catId == null ? 0 : catId);
		request.setAttribute("adm_tab", "culture");
		request.getRequestDispatcher("/WEB-INF/views/culture/AdminCultureList.jsp").forward(request, response);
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
			if ("add".equals(action)) {
				CulturePost post = readForm(request, true);
				String err = cultureBO.insert(acc, post);
				setResult(request, err, "Đã thêm bài viết văn hóa mới.");
			} else if ("update".equals(action) && id != null && id > 0) {
				CulturePost old = cultureBO.getById(acc, id);
				if (old == null) {
					CultureHelper.setFlash(request, false, "Không tìm thấy bài viết cần cập nhật.");
				} else {
					CulturePost post = readForm(request, old.isStatus());
					post.setId(id);
					String err = cultureBO.update(acc, post);
					setResult(request, err, "Đã cập nhật bài viết văn hóa.");
				}
			} else if (("hide".equals(action) || "restore".equals(action)) && id != null && id > 0) {
				boolean targetStatus = "restore".equals(action);
				boolean ok = cultureBO.updateStatus(acc, id, targetStatus);
				CultureHelper.setFlash(request, ok,
						ok ? (targetStatus ? "Đã khôi phục hiển thị bài viết." : "Đã ẩn bài viết.")
								: "Không thể cập nhật trạng thái bài viết.");
			} else if ("delete".equals(action) && id != null && id > 0) {
				boolean ok = cultureBO.delete(acc, id);
				CultureHelper.setFlash(request, ok,
						ok ? "Đã xóa vĩnh viễn bài viết văn hóa." : "Không thể xóa bài viết.");
			} else {
				CultureHelper.setFlash(request, false, "Thao tác không hợp lệ.");
			}
		} catch (Exception e) {
			e.printStackTrace();
			CultureHelper.setFlash(request, false, "Có lỗi xảy ra khi xử lý bài viết văn hóa.");
		}

		response.sendRedirect(request.getContextPath() + "/admin/culture");
	}

	private CulturePost readForm(HttpServletRequest request, boolean defaultStatus) {
		CulturePost post = new CulturePost();
		Integer catId = CultureHelper.parseInt(request.getParameter("catId"));
		post.setCatId(catId == null ? 0 : catId);
		post.setTitle(CultureHelper.text(request, "title"));
		post.setSummary(CultureHelper.text(request, "summary"));
		post.setAddress(CultureHelper.text(request, "address"));
		post.setImage(CultureHelper.text(request, "image"));
		post.setFeatured(request.getParameter("is_featured") != null);
		post.setStatus(defaultStatus);
		return post;
	}

	private void setResult(HttpServletRequest request, String err, String okMsg) {
		if (err == null) {
			CultureHelper.setFlash(request, true, okMsg);
		} else {
			CultureHelper.setFlash(request, false, err);
		}
	}
}
