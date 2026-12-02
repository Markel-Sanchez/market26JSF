/*
 * "Eskaintzak Kontsultatu" erabilpen kasuaren bean-a: eskaintzak bilatzen ditu
 * (EskaintzakKontsultatu.xhtml) eta aukeratutakoa erakusten du (EskaintzaIkusi.xhtml).
 */
package eredua.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import businessLogic.BLFacade;
import configuration.UtilDate;
import domain.Sale;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

// SessionScoped: bilaketaren emaitzak eta aukeratutako eskaintza orri batetik
// bestera mantentzen dira (EskaintzaIkusi-tik itzultzean taula ez da galtzen)
@Named("kontsultatu")
@SessionScoped
public class KontsultatuEskaintzakBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private String bilaketa = "";
	private List<Sale> eskaintzak = new ArrayList<>();
	private Sale aukeratua;

	public void bilatu() {
		BLFacade facadeBL = FacadeBean.getBusinessLogic();
		if (facadeBL == null) {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
					"Negozioaren logika ez dago eskuragarri (begiratu datu-basea)", null));
			return;
		}
		String testua = bilaketa == null ? "" : bilaketa;
		eskaintzak = facadeBL.getPublishedSales(testua, UtilDate.trim(new Date()));
	}

	// Taulako errenkada bakoitzeko "Ikusi" botoiak bere eskaintza pasatzen dio
	public String ikusi(Sale sale) {
		aukeratua = sale;
		return "ikusi";
	}

	public String getEgoeraIzena() {
		return aukeratua == null ? "" : Egoerak.izena(aukeratua.getStatus());
	}

	public String getBilaketa() {
		return bilaketa;
	}

	public void setBilaketa(String bilaketa) {
		this.bilaketa = bilaketa;
	}

	public List<Sale> getEskaintzak() {
		return eskaintzak;
	}

	public Sale getAukeratua() {
		return aukeratua;
	}
}
