package controller.culture;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * Tiện ích dùng chung cho các Servlet trong phân hệ culture.
 */
final class CultureHelper {

	private CultureHelper() {
	}

	static void moveFlash(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		if (session == null) {
			return;
		}
		Object ok = session.getAttribute("msg_ok");
		Object err = session.getAttribute("msg_err");
		if (ok != null) {
			request.setAttribute("ok", ok);
			session.removeAttribute("msg_ok");
		}
		if (err != null) {
			request.setAttribute("err", err);
			session.removeAttribute("msg_err");
		}
	}

	static void setFlash(HttpServletRequest request, boolean isOk, String message) {
		HttpSession session = request.getSession(true);
		session.setAttribute(isOk ? "msg_ok" : "msg_err", message);
	}

	static String text(HttpServletRequest request, String name) {
		String val = request.getParameter(name);
		return val == null ? "" : val.trim();
	}

	static Integer parseInt(String val) {
		if (val == null || val.trim().isEmpty()) {
			return null;
		}
		try {
			return Integer.parseInt(val.trim());
		} catch (NumberFormatException e) {
			return null;
		}
	}
}
