package controller.culture;

import java.io.IOException;
import java.util.List;
import java.util.Vector;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.bean.culture.CulturePost;
import model.bean.places.Place;
import model.bo.culture.CulturePostBO;
import model.bo.places.PlaceBO;

/**
 * Servlet trang Gợi ý lịch trình tham quan Hội An kết hợp dữ liệu di tích và văn hóa.
 */
@WebServlet("/culture/itinerary")
public class ItineraryServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private final CulturePostBO cultureBO = new CulturePostBO();
	private final PlaceBO placeBO = new PlaceBO();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");

		String duration = CultureHelper.text(request, "days");
		if (!"half".equals(duration) && !"2days".equals(duration)) {
			duration = "1day";
		}

		try {
			Vector<Place> places = placeBO.search(null, null, null, null, null, null, null, null);
			List<CulturePost> cultures = cultureBO.findAll(null, null, null);
			request.setAttribute("places", places);
			request.setAttribute("cultures", cultures);
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("err", "Không thể tải đầy đủ dữ liệu gợi ý lịch trình.");
		}

		request.setAttribute("duration", duration);
		request.setAttribute("nav_act", "culture");
		request.getRequestDispatcher("/WEB-INF/views/culture/Itinerary.jsp").forward(request, response);
	}
}
