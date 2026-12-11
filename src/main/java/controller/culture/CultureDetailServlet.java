package controller.culture;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.bean.culture.CulturePost;
import model.bo.culture.CulturePostBO;

/**
 * Servlet hiển thị chi tiết một bài viết văn hóa, làng nghề hoặc ẩm thực.
 */
@WebServlet("/culture/detail")
public class CultureDetailServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private final CulturePostBO cultureBO = new CulturePostBO();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");

		Integer id = CultureHelper.parseInt(request.getParameter("id"));
		if (id == null || id <= 0) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		try {
			CulturePost post = cultureBO.getById(null, id);
			if (post == null) {
				response.sendError(HttpServletResponse.SC_NOT_FOUND);
				return;
			}

			List<CulturePost> related = new ArrayList<>();
			for (CulturePost item : cultureBO.findAll(null, null, post.getCatId())) {
				if (item.getId() != post.getId()) {
					related.add(item);
				}
				if (related.size() >= 3) {
					break;
				}
			}

			request.setAttribute("post", post);
			request.setAttribute("relatedPosts", related);
		} catch (Exception e) {
			e.printStackTrace();
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			return;
		}

		request.setAttribute("nav_act", "culture");
		request.getRequestDispatcher("/WEB-INF/views/culture/CultureDetail.jsp").forward(request, response);
	}
}
