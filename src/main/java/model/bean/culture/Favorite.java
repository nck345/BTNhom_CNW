package model.bean.culture;

import java.sql.Timestamp;

/**
 * JavaBean ánh xạ bảng favorites kèm thông tin địa điểm đã lưu để hiển thị.
 */
public class Favorite {
	private int id;
	private int userId;
	private int placeId;
	private String placeTitle = "";
	private String placeSummary = "";
	private String placeAddress = "";
	private String openHours = "";
	private String placeImage = "";
	private String catName = "";
	private Timestamp createdAt;

	public Favorite() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getPlaceId() {
		return placeId;
	}

	public void setPlaceId(int placeId) {
		this.placeId = placeId;
	}

	public String getPlaceTitle() {
		return placeTitle;
	}

	public void setPlaceTitle(String placeTitle) {
		this.placeTitle = placeTitle;
	}

	public String getPlaceSummary() {
		return placeSummary;
	}

	public void setPlaceSummary(String placeSummary) {
		this.placeSummary = placeSummary;
	}

	public String getPlaceAddress() {
		return placeAddress;
	}

	public void setPlaceAddress(String placeAddress) {
		this.placeAddress = placeAddress;
	}

	public String getOpenHours() {
		return openHours;
	}

	public void setOpenHours(String openHours) {
		this.openHours = openHours;
	}

	public String getPlaceImage() {
		return placeImage;
	}

	public void setPlaceImage(String placeImage) {
		this.placeImage = placeImage;
	}

	public String getCatName() {
		return catName;
	}

	public void setCatName(String catName) {
		this.catName = catName;
	}

	public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}
}
