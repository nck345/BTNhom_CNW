package model.bo.places;

import java.util.Date;
import java.util.Vector;

import model.bean.account.Acc_bean;
import model.bean.places.Review;
import model.dao.places.ReviewDAO;


public class ReviewBO {

	private ReviewDAO reviewDAO = new ReviewDAO();

	private boolean isAdmin(Acc_bean acc) {
		return acc != null && "admin".equals(acc.getRole());
	}
	
	public boolean setStatus(Acc_bean acc, int id, boolean status) {
		Review old = reviewDAO.getById(id);
		if (!isAdmin(acc) || old == null) {
			return false;
		}
		old.setStatus(status);
		return reviewDAO.update(id, old);
	}
	
	private boolean isValid(Review review) {
		return review.getRate() >= 1 && review.getRate() <= 5
				&& review.getContent() != null
				&& !review.getContent().trim().isEmpty();
	}	

	public Vector<Review> getAll(Acc_bean acc){
		if (isAdmin(acc)) {
			return reviewDAO.getAll();
		}
		return reviewDAO.search(null, null, null, null, null, true);
	}

	public Review getById(Acc_bean acc, int id){
		Review result = reviewDAO.getById(id);
		if (result == null) {
			return null;
		}
		if (isAdmin(acc) || result.isStatus()) {
			return result;
		}
		return null;
	}

	// binh luan cua mot di tich
	public Vector<Review> getByPlaceId(Acc_bean acc, int place_id){
		Boolean status = isAdmin(acc) ? null : true;
		return reviewDAO.search(null, null, null, null, place_id, status);
	}

	public boolean insert(Acc_bean acc, Review review) {
		if (acc == null || review == null || !isValid(review)) {
			return false;
		}
		review.setUser_id(acc.getId());
		review.setDate(new Date());
		review.setStatus(true);
		
		return reviewDAO.insert(review);
	}

	public boolean delete(Acc_bean acc, int id) {
		if (acc == null || reviewDAO.getById(id) == null) {
			return false;
		}
		
		if (isAdmin(acc) || reviewDAO.getById(id).getUser_id() == acc.getId()) {
			return reviewDAO.delete(id);
		}
		return false;
	}

	public boolean update(Acc_bean acc, int id, Review review) {
		if (acc == null || review == null || !isValid(review)) {
			return false;
		}
		
		Review old = reviewDAO.getById(id);
		if (old == null || old.isStatus() == false || acc.getId() != old.getUser_id()) {
			return false;
		} 
		old.setContent(review.getContent());
		old.setRate(review.getRate());
		old.setDate(new Date());
		
		return reviewDAO.update(id, old);
	}

	public Vector<Review> search(Acc_bean acc, Integer rate, String content, Date date, Integer user_id, Integer place_id){
		Boolean status = isAdmin(acc) ? null : true;
		return reviewDAO.search(rate, content, date, user_id, place_id, status);
	}

}