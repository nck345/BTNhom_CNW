package model.bo.culture;

import java.util.Collections;
import java.util.List;

import model.bean.account.Acc_bean;
import model.bean.culture.Contact;
import model.dao.culture.ContactDAO;

/**
 * BO xử lý nghiệp vụ gửi góp ý, xem lịch sử góp ý cá nhân và quản trị hộp thư góp ý.
 */
public class ContactBO {
	private final ContactDAO dao = new ContactDAO();

	private boolean isAdmin(Acc_bean acc) {
		return acc != null && "admin".equals(acc.getRole());
	}

	public String submit(Contact contact) throws Exception {
		if (contact == null) {
			return "Dữ liệu góp ý không hợp lệ.";
		}
		String fullName = contact.getFullName() == null ? "" : contact.getFullName().trim();
		String email = contact.getEmail() == null ? "" : contact.getEmail().trim();
		String subject = contact.getSubject() == null ? "" : contact.getSubject().trim();
		String message = contact.getMessage() == null ? "" : contact.getMessage().trim();

		if (fullName.isEmpty() || fullName.length() > 100) {
			return "Họ tên không được để trống và tối đa 100 ký tự.";
		}
		if (email.isEmpty() || email.length() > 100 || !email.contains("@")) {
			return "Email không hợp lệ.";
		}
		if (subject.isEmpty() || subject.length() > 150) {
			return "Tiêu đề góp ý không được để trống và tối đa 150 ký tự.";
		}
		if (message.isEmpty() || message.length() > 500) {
			return "Nội dung góp ý không được để trống và tối đa 500 ký tự.";
		}

		contact.setFullName(fullName);
		contact.setEmail(email);
		contact.setSubject(subject);
		contact.setMessage(message);
		contact.setStatus(0);

		return dao.insert(contact) ? null : "Không thể gửi góp ý lúc này.";
	}

	public List<Contact> getByUser(Acc_bean acc) throws Exception {
		if (acc == null || acc.getId() <= 0) {
			return Collections.emptyList();
		}
		return dao.findByUserId(acc.getId());
	}

	public List<Contact> findAll(Acc_bean acc, String keyword, Integer status) throws Exception {
		if (!isAdmin(acc)) {
			return Collections.emptyList();
		}
		return dao.findAll(keyword, status);
	}

	public boolean updateStatus(Acc_bean acc, int id, int status) throws Exception {
		if (!isAdmin(acc) || id <= 0 || (status != 0 && status != 1)) {
			return false;
		}
		return dao.updateStatus(id, status);
	}

	public boolean delete(Acc_bean acc, int id) throws Exception {
		if (!isAdmin(acc) || id <= 0) {
			return false;
		}
		return dao.delete(id);
	}
}
