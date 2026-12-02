/*
 * "Erregistratu" erabilpen kasuaren bean-a (Erregistratu.xhtml): saltzaile
 * berria sortzen du eta, ondo badoa, saioa hasteko orrira bidaltzen du.
 */
package eredua.bean;

import java.io.Serializable;

import businessLogic.BLFacade;
import exceptions.SellerAlreadyExistException;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("erregistratu")
@SessionScoped
public class ErregistratuBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private String email;
	private String izena;
	private String pasahitza;
	private String pasahitza2;

	public String erregistratu() {
		FacesContext context = FacesContext.getCurrentInstance();
		BLFacade facadeBL = FacadeBean.getBusinessLogic();
		if (facadeBL == null) {
			errorea(context, "Negozioaren logika ez dago eskuragarri (begiratu datu-basea)");
			return null;
		}
		if (!pasahitza.equals(pasahitza2)) {
			errorea(context, "Pasahitzak ez dira berdinak");
			return null;
		}
		try {
			facadeBL.register(email, izena, pasahitza);
			garbitu();
			return "login";
		} catch (SellerAlreadyExistException e) {
			errorea(context, "Badago email hori duen saltzaile bat");
			return null;
		}
	}

	public String itxi() {
		garbitu();
		return "hasiera";
	}

	private void garbitu() {
		email = null;
		izena = null;
		pasahitza = null;
		pasahitza2 = null;
	}

	// null: mezua orri osoarena da (h:messages-ek erakusten du), ez osagai batena
	private void errorea(FacesContext context, String mezua) {
		context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, mezua, null));
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getIzena() {
		return izena;
	}

	public void setIzena(String izena) {
		this.izena = izena;
	}

	public String getPasahitza() {
		return pasahitza;
	}

	public void setPasahitza(String pasahitza) {
		this.pasahitza = pasahitza;
	}

	public String getPasahitza2() {
		return pasahitza2;
	}

	public void setPasahitza2(String pasahitza2) {
		this.pasahitza2 = pasahitza2;
	}
}
