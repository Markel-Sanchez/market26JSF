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
import domain.Seller;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

// SessionScoped: bilaketaren emaitzak eta aukeratutako eskaintza orri batetik
// bestera mantentzen dira (EskaintzaIkusi-tik itzultzean taula ez da galtzen)
@Named("kontsultatu")
@SessionScoped
public class KontsultatuEskaintzakBean implements Serializable {
	private static final long serialVersionUID = 1L;

	@Inject
	private SaioaBean saioa;

	private String bilaketa = "";
	private List<Sale> eskaintzak = new ArrayList<>();
	private Sale aukeratua;
	private String itzuliOrria = "kontsultatu";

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
		return ikusi(sale, "kontsultatu");
	}

	public String ikusi(Sale sale, String nondik) {
		aukeratua = sale;
		itzuliOrria = nondik;
		return "ikusi";
	}

	public String itzuli() {
		return itzuliOrria;
	}

	public String gogokoaAldatu() {
		BLFacade facadeBL = FacadeBean.getBusinessLogic();
		if (facadeBL == null || aukeratua == null || !saioa.isSaioaHasita()) {
			return null;
		}
		Seller eguneratua = facadeBL.gogokoaAldatu(saioa.getSaltzailea().getEmail(), aukeratua.getSaleNumber());
		if (eguneratua != null) {
			saioa.setSaltzailea(eguneratua);
		}
		return null;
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
		if (!saioa.isSaioaHasita() || eskaintzak == null) {
			return eskaintzak;
		}
		List<Sale> emaitza = new ArrayList<>(eskaintzak);
		emaitza.sort((a, b) -> Boolean.compare(saioa.isGogokoa(b), saioa.isGogokoa(a)));
		return emaitza;
	}

	public Sale getAukeratua() {
		return aukeratua;
	}
}
