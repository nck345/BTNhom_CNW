package model.dao.culture;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import model.bean.culture.Contact;
import model.dao.shared.Db_con;

/**
 * DAO truy vấn bảng contacts cho liên hệ góp ý và hộp thư quản trị.
 */
public class ContactDAO {

	private Contact mapRow(ResultSet rs) throws Exception {
		Contact c = new Contact();
		c.setId(rs.getInt("id"));
		int uid = rs.getInt("user_id");
		c.setUserId(rs.wasNull() ? null : uid);
		c.setFullName(rs.getString("full_name"));
		c.setEmail(rs.getString("email"));
		c.setSubject(rs.getString("subject"));
		c.setMessage(rs.getString("message"));
		c.setStatus(rs.getInt("status"));
		c.setCreatedAt(rs.getTimestamp("created_at"));
		return c;
	}

	public boolean insert(Contact contact) throws Exception {
		String sql = "INSERT INTO contacts(user_id, full_name, email, subject, message, status) VALUES(?, ?, ?, ?, ?, ?)";
		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql)) {
			if (contact.getUserId() == null) {
				ps.setNull(1, Types.INTEGER);
			} else {
				ps.setInt(1, contact.getUserId());
			}
			ps.setString(2, contact.getFullName());
			ps.setString(3, contact.getEmail());
			ps.setString(4, contact.getSubject());
			ps.setString(5, contact.getMessage());
			ps.setInt(6, contact.getStatus());
			return ps.executeUpdate() > 0;
		}
	}

	public List<Contact> findByUserId(int userId) throws Exception {
		List<Contact> list = new ArrayList<>();
		String sql = "SELECT id, user_id, full_name, email, subject, message, status, created_at "
				+ "FROM contacts WHERE user_id = ? ORDER BY created_at DESC, id DESC";
		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, userId);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					list.add(mapRow(rs));
				}
			}
		}
		return list;
	}

	public List<Contact> findAll(String keyword, Integer status) throws Exception {
		List<Contact> list = new ArrayList<>();
		StringBuilder sql = new StringBuilder(
				"SELECT id, user_id, full_name, email, subject, message, status, created_at FROM contacts WHERE 1=1");
		boolean hasKw = keyword != null && !keyword.trim().isEmpty();
		if (hasKw) {
			sql.append(" AND (full_name LIKE ? OR email LIKE ? OR subject LIKE ? OR message LIKE ?)");
		}
		if (status != null) {
			sql.append(" AND status = ?");
		}
		sql.append(" ORDER BY status ASC, created_at DESC, id DESC");

		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql.toString())) {
			int idx = 1;
			if (hasKw) {
				String pattern = "%" + keyword.trim() + "%";
				ps.setString(idx++, pattern);
				ps.setString(idx++, pattern);
				ps.setString(idx++, pattern);
				ps.setString(idx++, pattern);
			}
			if (status != null) {
				ps.setInt(idx, status);
			}
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					list.add(mapRow(rs));
				}
			}
		}
		return list;
	}

	public boolean updateStatus(int id, int status) throws Exception {
		String sql = "UPDATE contacts SET status = ? WHERE id = ?";
		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, status);
			ps.setInt(2, id);
			return ps.executeUpdate() > 0;
		}
	}

	public boolean delete(int id) throws Exception {
		String sql = "DELETE FROM contacts WHERE id = ?";
		try (Connection con = Db_con.get_con();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		}
	}
}
