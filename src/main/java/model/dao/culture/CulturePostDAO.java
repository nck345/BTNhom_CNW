package model.dao.culture;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.bean.culture.CulturePost;
import model.dao.shared.Db_con;

/**
 * DAO truy vấn bảng culture_posts qua Db_con dùng chung.
 */
public class CulturePostDAO {

	private CulturePost mapRow(ResultSet rs) throws Exception {
		return new CulturePost(
				rs.getInt("id"),
				rs.getInt("cat_id"),
				rs.getString("cat_name"),
				rs.getString("title"),
				rs.getString("summary"),
				rs.getString("address"),
				rs.getString("image"),
				rs.getBoolean("is_featured"),
				rs.getBoolean("status")
		);
	}

	/**
	 * Tìm kiếm và lọc bài viết văn hóa theo từ khóa, danh mục và trạng thái hiển thị.
	 */
	public List<CulturePost> findAll(String keyword, Integer catId, Boolean onlyActive) throws Exception {
		List<CulturePost> list = new ArrayList<>();
		StringBuilder sql = new StringBuilder(
				"SELECT u.id, u.cat_id, c.name AS cat_name, u.title, u.summary, u.address, u.image, u.is_featured, u.status "
						+ "FROM culture_posts u JOIN categories c ON u.cat_id = c.id WHERE 1=1");
		boolean hasKw = keyword != null && !keyword.trim().isEmpty();
		if (hasKw) {
			sql.append(" AND (u.title LIKE ? OR u.summary LIKE ? OR u.address LIKE ?)");
		}
		if (catId != null && catId > 0) {
			sql.append(" AND u.cat_id = ?");
		}
		if (onlyActive != null) {
			sql.append(" AND u.status = ?");
		}
		sql.append(" ORDER BY u.is_featured DESC, u.id DESC");

		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql.toString())) {
			int idx = 1;
			if (hasKw) {
				String pattern = "%" + keyword.trim() + "%";
				ps.setString(idx++, pattern);
				ps.setString(idx++, pattern);
				ps.setString(idx++, pattern);
			}
			if (catId != null && catId > 0) {
				ps.setInt(idx++, catId);
			}
			if (onlyActive != null) {
				ps.setBoolean(idx, onlyActive);
			}
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					list.add(mapRow(rs));
				}
			}
		}
		return list;
	}

	/**
	 * Lấy chi tiết một bài viết văn hóa theo ID; truyền onlyActive=true cho trang công khai.
	 */
	public CulturePost getById(int id, Boolean onlyActive) throws Exception {
		StringBuilder sql = new StringBuilder(
				"SELECT u.id, u.cat_id, c.name AS cat_name, u.title, u.summary, u.address, u.image, u.is_featured, u.status "
						+ "FROM culture_posts u JOIN categories c ON u.cat_id = c.id WHERE u.id = ?");
		if (onlyActive != null) {
			sql.append(" AND u.status = ?");
		}
		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql.toString())) {
			ps.setInt(1, id);
			if (onlyActive != null) {
				ps.setBoolean(2, onlyActive);
			}
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return mapRow(rs);
				}
			}
		}
		return null;
	}

	public boolean insert(CulturePost post) throws Exception {
		String sql = "INSERT INTO culture_posts(cat_id, title, summary, address, image, is_featured, status) "
				+ "VALUES(?, ?, ?, ?, ?, ?, ?)";
		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, post.getCatId());
			ps.setString(2, post.getTitle());
			ps.setString(3, post.getSummary());
			ps.setString(4, post.getAddress());
			ps.setString(5, post.getImage());
			ps.setBoolean(6, post.isFeatured());
			ps.setBoolean(7, post.isStatus());
			return ps.executeUpdate() > 0;
		}
	}

	public boolean update(CulturePost post) throws Exception {
		String sql = "UPDATE culture_posts SET cat_id = ?, title = ?, summary = ?, address = ?, image = ?, "
				+ "is_featured = ?, status = ? WHERE id = ?";
		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, post.getCatId());
			ps.setString(2, post.getTitle());
			ps.setString(3, post.getSummary());
			ps.setString(4, post.getAddress());
			ps.setString(5, post.getImage());
			ps.setBoolean(6, post.isFeatured());
			ps.setBoolean(7, post.isStatus());
			ps.setInt(8, post.getId());
			return ps.executeUpdate() > 0;
		}
	}

	public boolean updateStatus(int id, boolean status) throws Exception {
		String sql = "UPDATE culture_posts SET status = ? WHERE id = ?";
		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setBoolean(1, status);
			ps.setInt(2, id);
			return ps.executeUpdate() > 0;
		}
	}

	public boolean delete(int id) throws Exception {
		String sql = "DELETE FROM culture_posts WHERE id = ?";
		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		}
	}
}
