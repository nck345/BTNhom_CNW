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
import model.bean.places.Place;
import model.bo.account.Cat_bo;
import model.bo.places.PlaceBO;

@WebServlet("/admin/places")
public class AdminPlaceServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private PlaceBO placeBO = new PlaceBO();
	private Cat_bo catBO = new Cat_bo();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		if (!Auth_chk.req_adm(request, response)) {
			return;
		}
		Acc_bean acc = Auth_chk.cur_usr(request);

		// thong bao tu doPost, hien 1 lan roi xoa
		HttpSession session = request.getSession();
		Object msgOk = session.getAttribute("msg_ok");
		Object msgErr = session.getAttribute("msg_err");
		if (msgOk != null) {
			request.setAttribute("ok", msgOk);
			session.removeAttribute("msg_ok");
		}
		if (msgErr != null) {
			request.setAttribute("err", msgErr);
			session.removeAttribute("msg_err");
		}

		String keyword = request.getParameter("keyword");
		Integer catId = toInt(request.getParameter("catId"));
		Integer editId = toInt(request.getParameter("edit"));

		try {
			request.setAttribute("categories", catBO.find_all(null, "place"));
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("err", "Không tải được danh mục");
		}

		if (editId != null) {
			request.setAttribute("edit_place", placeBO.getById(acc, editId));
		}

		request.setAttribute("places",
				placeBO.search(acc, catId, keyword, null, null, null, null, null));
		request.setAttribute("adm_tab", "places");
		request.getRequestDispatcher("/WEB-INF/views/places/AdminPlaceList.jsp")
				.forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		if (!Auth_chk.req_adm(request, response)) {
			return;
		}
		Acc_bean acc = Auth_chk.cur_usr(request);
		HttpSession session = request.getSession();

		String action = request.getParameter("action");
		Integer id = toInt(request.getParameter("id"));
		boolean ok = false;

		if ("add".equals(action)) {
			Place place = new Place();
			if (readForm(request, place)) {
				ok = placeBO.insert(acc, place);
			}
		} else if (id != null) {
			Place old = placeBO.getById(acc, id);
			if (old != null) {
				if ("update".equals(action)) {
					if (readForm(request, old)) {
						ok = placeBO.update(acc, id, old);
					}
				} else if ("delete".equals(action)) {
					ok = placeBO.delete(acc, id);
				} else if ("restore".equals(action)) {
					old.setStatus(true);
					ok = placeBO.update(acc, id, old);
				}
			}
		}

		if (ok) {
			session.setAttribute("msg_ok", "Thao tác thành công");
		} else {
			session.setAttribute("msg_err", "Thao tác thất bại, hãy kiểm tra dữ liệu");
		}
		response.sendRedirect(request.getContextPath() + "/admin/places");
	}

	// doc form vao place, tra false neu thieu truong bat buoc
	private boolean readForm(HttpServletRequest request, Place place) {
		Integer catId = toInt(request.getParameter("catId"));
		String title = text(request, "title");
		String summary = text(request, "summary");
		String address = text(request, "address");
		if (catId == null || title.isEmpty() || summary.isEmpty() || address.isEmpty()) {
			return false;
		}
		place.setCat_id(catId);
		place.setTitle(title);
		place.setSummary(summary);
		place.setAddress(address);
		place.setOpen_hours(text(request, "open_hours"));
		place.setImage(text(request, "image"));
		place.setIs_featured(request.getParameter("is_featured") != null);
		return true;
	}

	private String text(HttpServletRequest request, String name) {
		String value = request.getParameter(name);
		return value == null ? "" : value.trim();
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