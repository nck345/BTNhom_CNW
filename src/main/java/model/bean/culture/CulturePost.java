package model.bean.culture;

/**
 * JavaBean ánh xạ bản ghi bảng culture_posts và tên danh mục đi kèm.
 */
public class CulturePost {
	private int id;
	private int catId;
	private String catName = "";
	private String title = "";
	private String summary = "";
	private String address = "";
	private String image = "";
	private boolean featured;
	private boolean status = true;

	public CulturePost() {
	}

	public CulturePost(int id, int catId, String catName, String title, String summary, String address,
			String image, boolean featured, boolean status) {
		this.id = id;
		this.catId = catId;
		this.catName = catName;
		this.title = title;
		this.summary = summary;
		this.address = address;
		this.image = image;
		this.featured = featured;
		this.status = status;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getCatId() {
		return catId;
	}

	public void setCatId(int catId) {
		this.catId = catId;
	}

	public String getCatName() {
		return catName;
	}

	public void setCatName(String catName) {
		this.catName = catName;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public boolean isFeatured() {
		return featured;
	}

	public void setFeatured(boolean featured) {
		this.featured = featured;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}
}
