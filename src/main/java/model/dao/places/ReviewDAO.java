package model.dao.places;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Date;
import java.util.Vector;

import model.bean.places.Review;

public class ReviewDAO {

	// join voi users de lay ten nguoi binh luan
	private static final String SELECT_REVIEW = "select r.*, u.full_name from reviews r join users u on r.user_id = u.id";

	private Review assignReview(ResultSet rs) throws SQLException {
		Review review = new Review();
		review.setId(rs.getInt("id"));
		review.setRate(rs.getInt("rate"));
		review.setContent(rs.getString("content"));
		review.setDate(rs.getTimestamp("date"));
		review.setUser_id(rs.getInt("user_id"));
		review.setPlace_id(rs.getInt("place_id"));
		review.setStatus(rs.getBoolean("status"));
		review.setFull_name(rs.getString("full_name"));
		return review;
	}

	// java.util.Date -> java.sql.Timestamp, giu null neu chua co ngay
	private Timestamp toTimestamp(Date date) {
		return date == null ? null : new Timestamp(date.getTime());
	}

	public Vector<Review> getAll() {
		Vector<Review> result = new Vector<Review>();
		String sql = SELECT_REVIEW + " order by r.date desc";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				result.add(assignReview(rs));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}

	public Review getById(int id) {
		String sql = SELECT_REVIEW + " where r.id = ?";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return assignReview(rs);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public boolean insert(Review review) {
		String sql = "insert into reviews(rate, content, date, user_id, place_id, status) values(?, ?, ?, ?, ?, ?)";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, review.getRate());
			ps.setString(2, review.getContent());
			ps.setTimestamp(3, toTimestamp(review.getDate()));
			ps.setInt(4, review.getUser_id());
			ps.setInt(5, review.getPlace_id());
			ps.setBoolean(6, review.isStatus());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean delete(int id) {
		String sql = "update reviews set status = 0 where id = ?";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean update(int id, Review review) {
		String sql = "update reviews set rate = ?, content = ?, date = ?, user_id = ?, place_id = ?, status = ? where id = ?";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, review.getRate());
			ps.setString(2, review.getContent());
			ps.setTimestamp(3, toTimestamp(review.getDate()));
			ps.setInt(4, review.getUser_id());
			ps.setInt(5, review.getPlace_id());
			ps.setBoolean(6, review.isStatus());
			ps.setInt(7, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public Vector<Review> search(Integer rate, String content, Date date, Integer user_id, Integer place_id, Boolean status) {
		Vector<Review> result = new Vector<Review>();
		String sql = SELECT_REVIEW + " where 1 = 1";
		Vector<Object> params = new Vector<Object>();

		if (rate != null) {
			sql += " and r.rate = ?";
			params.add(rate);
		}
		if (content != null && !content.trim().isEmpty()) {
			sql += " and r.content like ?";
			params.add("%" + content.trim() + "%");
		}
		if (date != null) {
			// chi so sanh phan ngay, bo qua gio
			sql += " and date(r.`date`) = ?";
			params.add(new java.sql.Date(date.getTime()));
		}
		if (user_id != null) {
			sql += " and r.user_id = ?";
			params.add(user_id);
		}
		if (place_id != null) {
			sql += " and r.place_id = ?";
			params.add(place_id);
		}
		if (status != null) {
			sql += " and r.status = ?";
			params.add(status);
		}
		sql += " order by r.date desc";

		try (Connection conn = DBConnection.getConnection();
				PreparedStatement ps = conn.prepareStatement(sql)) {

			for (int i = 0; i < params.size(); i++) {
				ps.setObject(i + 1, params.get(i));
			}

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					result.add(assignReview(rs));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}
}