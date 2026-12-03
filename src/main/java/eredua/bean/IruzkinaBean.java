/*
 * Iruzkinen bean-a (EskaintzaIkusi.xhtml): ikusten ari garen eskaintzaren iruzkinak
 * erakusten ditu eta saioa hasita duen erabiltzaileari iruzkin berri bat gehitzen uzten dio.
 */
package eredua.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import businessLogic.BLFacade;
import domain.Iruzkina;
import domain.Sale;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("iruzkina")
@SessionScoped
public class IruzkinaBean implements Serializable {
	private static final long serialVersionUID = 1L;

	// Saioko beste bi bean-ak: nork idazten duen (saioa) eta zein eskaintza ikusten ari den (kontsultatu)
	@Inject
	private SaioaBean saioa;
	@Inject
	private KontsultatuEskaintzakBean kontsultatu;

	private int puntuazioa = 5;
	private String testua;

	public String gehitu() {
		FacesContext context = FacesContext.getCurrentInstance();
		BLFacade facadeBL = FacadeBean.getBusinessLogic();
		Sale sale = kontsultatu.getAukeratua();
		if (facadeBL == null || sale == null) {
			errorea(context, "Ezin izan da iruzkina gehitu");
			return null;
		}
		if (!saioa.isSaioaHasita()) {
			errorea(context, "Saioa hasi behar duzu iruzkin bat idazteko");
			return null;
		}
		Iruzkina berria = facadeBL.iruzkinaGehitu(sale.getSaleNumber(), saioa.getSaltzailea().getName(),
				puntuazioa, testua);
		if (berria == null) {
			errorea(context, "Ezin izan da iruzkina gehitu: eskaintza ez da existitzen");
			return null;
		}
		context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Iruzkina gehituta", null));
		puntuazioa = 5;
		testua = null;
		return null;
	}

	private void errorea(FacesContext context, String mezua) {
		context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, mezua, null));
	}

	public List<Iruzkina> getIruzkinak() {
		BLFacade facadeBL = FacadeBean.getBusinessLogic();
		Sale sale = kontsultatu.getAukeratua();
		if (facadeBL == null || sale == null)
			return new ArrayList<>();
		return facadeBL.getIruzkinak(sale.getSaleNumber());
	}

	public int getPuntuazioa() {
		return puntuazioa;
	}

	public void setPuntuazioa(int puntuazioa) {
		this.puntuazioa = puntuazioa;
	}

	public String getTestua() {
		return testua;
	}

	public void setTestua(String testua) {
		this.testua = testua;
	}
}
