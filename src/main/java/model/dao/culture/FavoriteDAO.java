package model.dao.culture;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.bean.culture.Favorite;
import model.bean.places.Place;
import model.dao.shared.Db_con;

/**
 * DAO quản lý danh sách địa điểm yêu thích trong bảng favorites.
 */
public class FavoriteDAO {

	public List<Favorite> findByUserId(int userId) throws Exception {
		List<Favorite> list = new ArrayList<>();
		String sql = "SELECT f.id, f.user_id, f.place_id, f.created_at, "
				+ "p.title, p.summary, p.address, p.open_hours, p.image, c.name AS cat_name "
				+ "FROM favorites f "
				+ "JOIN places p ON f.place_id = p.id "
				+ "JOIN categories c ON p.cat_id = c.id "
				+ "WHERE f.user_id = ? AND p.status = 1 "
				+ "ORDER BY f.created_at DESC, f.id DESC";
		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, userId);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Favorite fav = new Favorite();
					fav.setId(rs.getInt("id"));
					fav.setUserId(rs.getInt("user_id"));
					fav.setPlaceId(rs.getInt("place_id"));
					fav.setCreatedAt(rs.getTimestamp("created_at"));
					fav.setPlaceTitle(rs.getString("title"));
					fav.setPlaceSummary(rs.getString("summary"));
					fav.setPlaceAddress(rs.getString("address"));
					fav.setOpenHours(rs.getString("open_hours"));
					fav.setPlaceImage(rs.getString("image"));
					fav.setCatName(rs.getString("cat_name"));
					list.add(fav);
				}
			}
		}
		return list;
	}

	/**
	 * Lấy các địa điểm đang hiển thị mà thành viên chưa lưu để gợi ý lưu nhanh.
	 */
	public List<Place> findUnsavedPlaces(int userId) throws Exception {
		List<Place> list = new ArrayList<>();
		String sql = "SELECT p.id, p.cat_id, p.title, p.summary, p.address, p.open_hours, p.image, p.is_featured, p.status "
				+ "FROM places p "
				+ "WHERE p.status = 1 "
				+ "AND NOT EXISTS (SELECT 1 FROM favorites f WHERE f.user_id = ? AND f.place_id = p.id) "
				+ "ORDER BY p.is_featured DESC, p.id DESC";
		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, userId);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Place place = new Place();
					place.setId(rs.getInt("id"));
					place.setCat_id(rs.getInt("cat_id"));
					place.setTitle(rs.getString("title"));
					place.setSummary(rs.getString("summary"));
					place.setAddress(rs.getString("address"));
					place.setOpen_hours(rs.getString("open_hours"));
					place.setImage(rs.getString("image"));
					place.setIs_featured(rs.getBoolean("is_featured"));
					place.setStatus(rs.getBoolean("status"));
					list.add(place);
				}
			}
		}
		return list;
	}

	public boolean exists(int userId, int placeId) throws Exception {
		String sql = "SELECT 1 FROM favorites WHERE user_id = ? AND place_id = ? LIMIT 1";
		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, userId);
			ps.setInt(2, placeId);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		}
	}

	public boolean isActivePlace(int placeId) throws Exception {
		String sql = "SELECT 1 FROM places WHERE id = ? AND status = 1 LIMIT 1";
		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, placeId);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next();
			}
		}
	}

	public boolean add(int userId, int placeId) throws Exception {
		String sql = "INSERT INTO favorites(user_id, place_id) VALUES(?, ?)";
		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, userId);
			ps.setInt(2, placeId);
			return ps.executeUpdate() > 0;
		}
	}

	public boolean remove(int userId, int placeId) throws Exception {
		String sql = "DELETE FROM favorites WHERE user_id = ? AND place_id = ?";
		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, userId);
			ps.setInt(2, placeId);
			return ps.executeUpdate() > 0;
		}
	}
}
