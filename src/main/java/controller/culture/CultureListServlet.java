package controller.culture;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.shared.Auth_chk;
import model.bo.account.Cat_bo;
import model.bo.culture.CulturePostBO;

/**
 * Servlet hiển thị và lọc danh sách bài viết Văn hóa, Làng nghề và Ẩm thực.
 */
@WebServlet("/culture")
public class CultureListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private final CulturePostBO cultureBO = new CulturePostBO();
	private final Cat_bo catBO = new Cat_bo();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");

		String keyword = CultureHelper.text(request, "keyword");
		Integer catId = CultureHelper.parseInt(request.getParameter("catId"));

		try {
			request.setAttribute("categories", catBO.find_all(null, "culture"));
			// Trang công khai luôn chỉ hiển thị bài viết đang bật (truyền null thay vì admin)
			request.setAttribute("posts", cultureBO.findAll(null, keyword, catId));
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("err", "Không thể tải danh sách bài viết văn hóa.");
		}

		request.setAttribute("keyword", keyword);
		request.setAttribute("catId", catId == null ? 0 : catId);
		request.setAttribute("isLoggedIn", Auth_chk.cur_usr(request) != null);
		request.setAttribute("nav_act", "culture");
		request.getRequestDispatcher("/WEB-INF/views/culture/CultureList.jsp").forward(request, response);
	}
}
