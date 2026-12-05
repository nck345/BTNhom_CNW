package controller.places;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.mysql.cj.Session;

import controller.shared.Auth_chk;
import model.bean.account.Acc_bean;
import model.bo.account.Cat_bo;
import model.bo.places.PlaceBO;

@WebServlet("/places")
public class PlaceListServlet extends HttpServlet{
	
	private static final long serialVersionUID = 1L;
	private PlaceBO placeBO = new PlaceBO();
	private Cat_bo catBO = new Cat_bo();
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");
		
//		Đặt mã hóa: request.setCharacterEncoding("UTF-8").
//		Lấy tài khoản: Auth_chk.cur_usr(request). Trang cần quyền thì gọi req_usr hoặc req_adm trước, trả false thì return.
//		Đọc tham số: getParameter.
//		Kiểm tra và đổi kiểu: ô trống, số sai.
//		Gọi BO.
//		Xử lý không có dữ liệu: sendError(404) rồi return.
//		Đưa dữ liệu sang JSP: setAttribute.
//		forward sang JSP.
		try {
			request.setAttribute("categories", catBO.find_all(null, "place"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		String keyword = request.getParameter("keyword");
//		System.out.println(keyword);
		Integer catId = null;
		String catIdreq = request.getParameter("catId");
		if (catIdreq != null && !catIdreq.trim().isEmpty() ) {
			try {
				catId = Integer.parseInt(request.getParameter("catId"));
//				System.out.println(catId);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		
		
		request.setAttribute("places", placeBO.search(null, catId, keyword, null, null, null, null, null));
		request.getRequestDispatcher("/WEB-INF/views/places/PlaceList.jsp").forward(request, response);
		
			
	}
	// do post
//	Đặt mã hóa trước khi đọc tham số.
//	Kiểm tra quyền: req_usr hoặc req_adm, trả false thì return.
//	Lấy tài khoản: Auth_chk.cur_usr(request).
//	Đọc tham số.
//	Kiểm tra và đổi kiểu, sai thì sendError(400) rồi return.
//	Tạo object và gán dữ liệu (khi thêm, sửa).
//	Gọi BO, nhận kết quả true/false.
//	sendRedirect về trang phù hợp, có thể kèm báo lỗi.
}
