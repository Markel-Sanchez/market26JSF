/*
 * "Saioa Hasi" erabilpen kasuaren bean-a (Login.xhtml). Saioa hasi duen saltzailea
 * gordetzen du saio osorako, eta zein hasiera-orritara itzuli erabakitzen du.
 */
package eredua.bean;

import java.io.Serializable;

import businessLogic.BLFacade;
import domain.Seller;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("saioa")
@SessionScoped
public class SaioaBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private String email;
	private String pasahitza;
	private Seller saltzailea;

	// Itzultzen den testua ("ok" / "error") faces-config.xml-ko nabigazio-erregelek
	// erabiltzen dute hurrengo orria aukeratzeko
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

	// Saioa hasita badago saltzailearen hasiera-orrira, bestela hasiera-orri orokorrera
	public String hasiera() {
		if (saltzailea == null)
			return "hasiera";
		return "saltzaileHasiera";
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
