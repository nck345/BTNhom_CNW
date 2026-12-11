package model.bo.culture;

import java.util.List;

import model.bean.account.Acc_bean;
import model.bean.account.Cat_bean;
import model.bean.culture.CulturePost;
import model.bo.account.Cat_bo;
import model.dao.culture.CulturePostDAO;

/**
 * BO xử lý nghiệp vụ và phân quyền cho bài viết văn hóa, làng nghề, ẩm thực.
 */
public class CulturePostBO {
	private final CulturePostDAO dao = new CulturePostDAO();
	private final Cat_bo catBO = new Cat_bo();

	private boolean isAdmin(Acc_bean acc) {
		return acc != null && "admin".equals(acc.getRole());
	}

	private String normalizeAndValidate(CulturePost post) throws Exception {
		if (post == null) {
			return "Dữ liệu bài viết không hợp lệ.";
		}
		String title = post.getTitle() == null ? "" : post.getTitle().trim();
		String summary = post.getSummary() == null ? "" : post.getSummary().trim();
		String address = post.getAddress() == null ? "" : post.getAddress().trim();
		String image = post.getImage() == null ? "" : post.getImage().trim();

		if (title.isEmpty() || title.length() > 150) {
			return "Tiêu đề không được để trống và tối đa 150 ký tự.";
		}
		if (summary.isEmpty() || summary.length() > 300) {
			return "Mô tả tóm tắt không được để trống và tối đa 300 ký tự.";
		}
		if (address.length() > 255) {
			return "Địa chỉ tối đa 255 ký tự.";
		}
		if (image.length() > 255) {
			return "Đường dẫn ảnh tối đa 255 ký tự.";
		}

		Cat_bean cat = catBO.get_by(post.getCatId());
		if (cat == null || !"culture".equals(cat.getType())) {
			return "Danh mục văn hóa không hợp lệ.";
		}

		post.setTitle(title);
		post.setSummary(summary);
		post.setAddress(address);
		post.setImage(image);
		return null;
	}

	public List<CulturePost> findAll(Acc_bean acc, String keyword, Integer catId) throws Exception {
		Boolean onlyActive = isAdmin(acc) ? null : Boolean.TRUE;
		return dao.findAll(keyword, catId, onlyActive);
	}

	public CulturePost getById(Acc_bean acc, int id) throws Exception {
		if (id <= 0) {
			return null;
		}
		Boolean onlyActive = isAdmin(acc) ? null : Boolean.TRUE;
		return dao.getById(id, onlyActive);
	}

	public String insert(Acc_bean acc, CulturePost post) throws Exception {
		if (!isAdmin(acc)) {
			return "Bạn không có quyền thực hiện thao tác này.";
		}
		String err = normalizeAndValidate(post);
		if (err != null) {
			return err;
		}
		return dao.insert(post) ? null : "Không thể thêm bài viết văn hóa.";
	}

	public String update(Acc_bean acc, CulturePost post) throws Exception {
		if (!isAdmin(acc)) {
			return "Bạn không có quyền thực hiện thao tác này.";
		}
		if (post == null || post.getId() <= 0) {
			return "Mã bài viết không hợp lệ.";
		}
		String err = normalizeAndValidate(post);
		if (err != null) {
			return err;
		}
		return dao.update(post) ? null : "Không thể cập nhật bài viết văn hóa.";
	}

	public boolean updateStatus(Acc_bean acc, int id, boolean status) throws Exception {
		if (!isAdmin(acc) || id <= 0) {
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
