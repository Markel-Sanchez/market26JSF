package eredua.bean;

import java.io.Serializable;

import businessLogic.BLFacade;
import domain.Seller;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

/**
 * "Saioa Hasi" erabilpen kasuaren bean-a. Saioa hasi duen saltzailea gordetzen du.
 */
@Named("saioa")
@SessionScoped
public class SaioaBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private String email;
	private String pasahitza;
	private Seller saltzailea;

	public String egiaztatu() {
		BLFacade facadeBL = FacadeBean.getBusinessLogic();
		if (facadeBL == null) {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
					"Negozioaren logika ez dago eskuragarri (begiratu datu-basea)", null));
			return null;
		}
		Seller seller = facadeBL.login(email, pasahitza);
		pasahitza = null;
		if (seller == null)
			return "error";
		saltzailea = seller;
		return "ok";
	}

	public String saioaItxi() {
		saltzailea = null;
		email = null;
		return "hasiera";
	}

	public boolean isSaioaHasita() {
		return saltzailea != null;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPasahitza() {
		return pasahitza;
	}

	public void setPasahitza(String pasahitza) {
		this.pasahitza = pasahitza;
	}

	public Seller getSaltzailea() {
		return saltzailea;
	}

	public void setSaltzailea(Seller saltzailea) {
		this.saltzailea = saltzailea;
	}
}
