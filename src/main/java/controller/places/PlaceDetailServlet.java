package controller.places;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.bean.places.Place;
import model.bo.places.PlaceBO;
import model.bo.places.PlaceImageBO;
import model.bo.places.ReviewBO;

@WebServlet("/places/detail")
public class PlaceDetailServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private PlaceBO placeBO = new PlaceBO();
	private PlaceImageBO placeImageBO = new PlaceImageBO();
	private ReviewBO reviewBO = new ReviewBO();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

		int id;
		try {
			id = Integer.parseInt(request.getParameter("id"));
		} catch (NumberFormatException e) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		// trang cong khai: truyen null de chi lay du lieu dang hien
		Place place = placeBO.getById(null, id);
		if (place == null) {
			response.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}

		// thong bao tu ReviewServlet, hien 1 lan roi xoa
		HttpSession session = request.getSession(false);
		if (session != null) {
			request.setAttribute("ok", session.getAttribute("msg_ok"));
			request.setAttribute("err", session.getAttribute("msg_err"));
			session.removeAttribute("msg_ok");
			session.removeAttribute("msg_err");
		}

		request.setAttribute("place", place);
		request.setAttribute("images", placeImageBO.getByPlaceId(null, id));
		request.setAttribute("reviews", reviewBO.getByPlaceId(null, id));
		request.getRequestDispatcher("/WEB-INF/views/places/PlaceDetail.jsp").forward(request, response);
	}
}
