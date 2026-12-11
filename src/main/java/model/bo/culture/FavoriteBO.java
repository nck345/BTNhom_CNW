package model.bo.culture;

import java.util.Collections;
import java.util.List;

import model.bean.account.Acc_bean;
import model.bean.culture.Favorite;
import model.bean.places.Place;
import model.dao.culture.FavoriteDAO;

/**
 * BO xử lý nghiệp vụ lưu / bỏ lưu địa điểm yêu thích theo tài khoản thành viên.
 */
public class FavoriteBO {
	private final FavoriteDAO dao = new FavoriteDAO();

	private boolean isLoggedIn(Acc_bean acc) {
		return acc != null && acc.getId() > 0;
	}

	public List<Favorite> getByUser(Acc_bean acc) throws Exception {
		if (!isLoggedIn(acc)) {
			return Collections.emptyList();
		}
		return dao.findByUserId(acc.getId());
	}

	public List<Place> getUnsavedPlaces(Acc_bean acc) throws Exception {
		if (!isLoggedIn(acc)) {
			return Collections.emptyList();
		}
		return dao.findUnsavedPlaces(acc.getId());
	}

	public String add(Acc_bean acc, int placeId) throws Exception {
		if (!isLoggedIn(acc)) {
			return "Vui lòng đăng nhập để lưu địa điểm yêu thích.";
		}
		if (placeId <= 0 || !dao.isActivePlace(placeId)) {
			return "Địa điểm không tồn tại hoặc đang bị ẩn.";
		}
		if (dao.exists(acc.getId(), placeId)) {
			return "Địa điểm này đã nằm trong danh sách yêu thích của bạn.";
		}
		return dao.add(acc.getId(), placeId) ? null : "Không thể lưu địa điểm yêu thích.";
	}

	public String remove(Acc_bean acc, int placeId) throws Exception {
		if (!isLoggedIn(acc)) {
			return "Vui lòng đăng nhập để thực hiện thao tác này.";
		}
		if (placeId <= 0) {
			return "Mã địa điểm không hợp lệ.";
		}
		return dao.remove(acc.getId(), placeId) ? null : "Không tìm thấy địa điểm cần bỏ lưu.";
	}
}
