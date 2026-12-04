package model.dao.places;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import model.bean.places.PlaceImage;

public class PlaceImageDAO {

	private PlaceImage assignPlaceImage(ResultSet rs) throws SQLException {
		PlaceImage placeImage = new PlaceImage();
		placeImage.setId(rs.getInt("id"));
		placeImage.setPlace_id(rs.getInt("place_id"));
		placeImage.setImage(rs.getString("image"));
		placeImage.setStatus(rs.getBoolean("status"));
		return placeImage;
	}

	public Vector<PlaceImage> getAll() {
		Vector<PlaceImage> result = new Vector<PlaceImage>();
		String sql = "select * from place_images";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				result.add(assignPlaceImage(rs));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}

	public PlaceImage getById(int id) {
		String sql = "select * from place_images where id = ?";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return assignPlaceImage(rs);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public boolean insert(PlaceImage placeImage) {
		String sql = "insert into place_images(place_id, image, status) values(?, ?, ?)";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, placeImage.getPlace_id());
			ps.setString(2, placeImage.getImage());
			ps.setBoolean(3, placeImage.isStatus());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean delete(int id) {
		String sql = "update place_images set status = 0 where id = ?";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean update(int id, PlaceImage placeImage) {
		String sql = "update place_images set place_id = ?, image = ?, status = ? where id = ?";
		
		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, placeImage.getPlace_id());
			ps.setString(2, placeImage.getImage());
			ps.setBoolean(3, placeImage.isStatus());
			ps.setInt(4, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public Vector<PlaceImage> search(Integer place_id, String image, Boolean status) {
		Vector<PlaceImage> result = new Vector<PlaceImage>();
		String sql = "select * from place_images where 1 = 1";
		Vector<Object> params = new Vector<Object>();

		if (place_id != null) {
			sql += " and place_id = ?";
			params.add(place_id);
		}
		if (image != null && !image.trim().isEmpty()) {
			sql += " and image like ?";
			params.add("%" + image.trim() + "%");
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
					result.add(assignPlaceImage(rs));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}
}