package model.bo.places;

import java.util.Vector;

import model.bean.account.Acc_bean;
import model.bean.places.Place;
import model.dao.places.PlaceDAO;


public class PlaceBO {
	
	private PlaceDAO placeDAO = new PlaceDAO();
	private boolean isAdmin(Acc_bean acc) {
		return acc != null && "admin".equals(acc.getRole());
	}
	
	public Vector<Place> getAll(Acc_bean acc){
		if (isAdmin(acc)) {
			return placeDAO.getAll();
		}
		return placeDAO.search(null, null, null, null, null, null, null, true);
	}
	
	public Place getById(Acc_bean acc, int id){
		Place result = placeDAO.getById(id);
		if (result == null) {
			return null;
		}
		if (isAdmin(acc) || (result.isStatus() == true)) {
			return result;
		}
		return null;
		
	}
	
	public boolean insert(Acc_bean acc, Place place) {
		if (!isAdmin(acc) || place == null) {
			return false;
		}
		return placeDAO.insert(place);
	}

	public boolean delete(Acc_bean acc, int id) {
		if (!isAdmin(acc)) {
			return false;
		}
		return placeDAO.delete(id);
	}

	public boolean update(Acc_bean acc, int id, Place place) {
		if (!isAdmin(acc) || place == null) {
			return false;
		}
		return placeDAO.update(id, place);
	}
	
	public Vector<Place> search(Acc_bean acc, Integer cat_id, String title, String summary, String address, String open_hours, String image, Boolean is_featured){
		if (isAdmin(acc)) {
			return placeDAO.search(cat_id, title, summary, address, open_hours, image, is_featured, null);
		}
		return placeDAO.search(cat_id, title, summary, address, open_hours, image, is_featured, true);
		
	}
	
}
