package controller.culture;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import controller.shared.Auth_chk;
import model.bean.account.Acc_bean;
import model.bean.culture.Contact;
import model.bo.culture.ContactBO;

/**
 * Servlet trang Liên hệ góp ý và theo dõi trạng thái góp ý đã gửi của thành viên.
 */
@WebServlet("/culture/contact")
public class ContactServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private final ContactBO contactBO = new ContactBO();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");

		CultureHelper.moveFlash(request);
		Acc_bean acc = Auth_chk.cur_usr(request);
		if (acc != null) {
			try {
				request.setAttribute("myContacts", contactBO.getByUser(acc));
			} catch (Exception e) {
				e.printStackTrace();
				request.setAttribute("err", "Không thể tải danh sách góp ý đã gửi.");
			}
		}

		request.setAttribute("nav_act", "contact");
		request.getRequestDispatcher("/WEB-INF/views/culture/Contact.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

		Acc_bean acc = Auth_chk.cur_usr(request);
		Contact contact = new Contact();
		if (acc != null) {
			contact.setUserId(acc.getId());
		}
		contact.setFullName(CultureHelper.text(request, "fullName"));
		contact.setEmail(CultureHelper.text(request, "email"));
		contact.setSubject(CultureHelper.text(request, "subject"));
		contact.setMessage(CultureHelper.text(request, "message"));

		try {
			String err = contactBO.submit(contact);
			if (err == null) {
				CultureHelper.setFlash(request, true, "Cảm ơn bạn đã gửi góp ý. Ban quản trị sẽ xem xét sớm nhất.");
			} else {
				CultureHelper.setFlash(request, false, err);
			}
		} catch (Exception e) {
			e.printStackTrace();
			CultureHelper.setFlash(request, false, "Không thể gửi góp ý lúc này.");
		}

		response.sendRedirect(request.getContextPath() + "/culture/contact");
	}
}
