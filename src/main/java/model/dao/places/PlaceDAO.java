package model.dao.places;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import model.bean.places.Place;
import model.dao.places.DBConnection;

public class PlaceDAO {

	private Place assignPlace(ResultSet rs) throws SQLException {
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
		return place;
	}

	public Vector<Place> getAll() {
		Vector<Place> result = new Vector<Place>();
		String sql = "select * from places";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				result.add(assignPlace(rs));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}

	public Place getById(int id) {
		String sql = "select * from places where id = ?";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return assignPlace(rs);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public boolean insert(Place place) {
		String sql = "insert into places(cat_id, title, summary, address, open_hours, image, is_featured, status) values(?, ?, ?, ?, ?, ?, ?, ?)";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, place.getCat_id());
			ps.setString(2, place.getTitle());
			ps.setString(3, place.getSummary());
			ps.setString(4, place.getAddress());
			ps.setString(5, place.getOpen_hours());
			ps.setString(6, place.getImage());
			ps.setBoolean(7, place.isIs_featured());
			ps.setBoolean(8, place.isStatus());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean delete(int id) {
		String sql = "update places set status = 0 where id = ?";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean update(int id, Place place) {
		String sql = "update places set cat_id = ?, title = ?, summary = ?, address = ?, open_hours = ?, image = ?, is_featured = ?, status = ? where id = ?";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, place.getCat_id());
			ps.setString(2, place.getTitle());
			ps.setString(3, place.getSummary());
			ps.setString(4, place.getAddress());
			ps.setString(5, place.getOpen_hours());
			ps.setString(6, place.getImage());
			ps.setBoolean(7, place.isIs_featured());
			ps.setBoolean(8, place.isStatus());
			ps.setInt(9, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public Vector<Place> search(Integer cat_id, String title, String summary, String address, String open_hours,
			String image, Boolean is_featured, Boolean status) {
		Vector<Place> result = new Vector<Place>();
		String sql = "select * from places where 1 = 1";
		Vector<Object> params = new Vector<Object>();

		if (cat_id != null) {
			sql += " and cat_id = ?";
			params.add(cat_id);
		}
		if (title != null && !title.trim().isEmpty()) {
			sql += " and title like ?";
			params.add("%" + title.trim() + "%");
		}
		if (summary != null && !summary.trim().isEmpty()) {
			sql += " and summary like ?";
			params.add("%" + summary.trim() + "%");
		}
		if (address != null && !address.trim().isEmpty()) {
			sql += " and address like ?";
			params.add("%" + address.trim() + "%");
		}
		if (open_hours != null && !open_hours.trim().isEmpty()) {
			sql += " and open_hours like ?";
			params.add("%" + open_hours.trim() + "%");
		}
		if (image != null && !image.trim().isEmpty()) {
			sql += " and image like ?";
			params.add("%" + image.trim() + "%");
		}
		if (is_featured != null) {
			sql += " and is_featured = ?";
			params.add(is_featured);
		}
		if (status != null) {
			sql += " and status = ?";
			params.add(status);
		}

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			for (int i = 0; i < params.size(); i++) {
				ps.setObject(i + 1, params.get(i));
			}

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					result.add(assignPlace(rs));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}
}