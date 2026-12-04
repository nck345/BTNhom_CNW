package model.bo.places;

import java.util.Vector;

import model.bean.account.Acc_bean;
import model.bean.places.PlaceImage;
import model.dao.places.PlaceImageDAO;


public class PlaceImageBO {

	private PlaceImageDAO placeImageDAO = new PlaceImageDAO();
	private PlaceBO placeBO = new PlaceBO();

	private boolean isAdmin(Acc_bean acc) {
		return acc != null && "admin".equals(acc.getRole());
	}

	public Vector<PlaceImage> getAll(Acc_bean acc){
		if (isAdmin(acc)) {
			return placeImageDAO.getAll();
		}
		return new Vector<PlaceImage>();
	}

	public PlaceImage getById(Acc_bean acc, int id){
		PlaceImage result = placeImageDAO.getById(id);
		if (result == null || placeBO.getById(acc, result.getPlace_id()) == null || (!isAdmin(acc) && !result.isStatus())) {
			return null;
		}
		return result;
	}

	// thu vien anh cua mot di tich
	public Vector<PlaceImage> getByPlaceId(Acc_bean acc, int place_id){
		if (placeBO.getById(acc, place_id) == null) {
			return new Vector<PlaceImage>();
		}
		Boolean status = isAdmin(acc) ? null : true;
		return placeImageDAO.search(place_id, null, status);
	}

	public boolean insert(Acc_bean acc, PlaceImage placeImage) {
		if (!isAdmin(acc) || placeImage == null) {
			return false;
		}
		return placeImageDAO.insert(placeImage);
	}

	public boolean delete(Acc_bean acc, int id) {
		if (!isAdmin(acc)) {
			return false;
		}
		return placeImageDAO.delete(id);
	}

	public boolean update(Acc_bean acc, int id, PlaceImage placeImage) {
		if (!isAdmin(acc) || placeImage == null) {
			return false;
		}
		return placeImageDAO.update(id, placeImage);
	}

}