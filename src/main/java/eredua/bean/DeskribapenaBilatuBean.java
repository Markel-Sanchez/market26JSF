package eredua.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import businessLogic.BLFacade;
import domain.Sale;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("deskribapenaBilatu")
@SessionScoped
public class DeskribapenaBilatuBean implements Serializable {
	private static final long serialVersionUID = 1L;

	@Inject
	private SaioaBean saioa;

	private String deskribapena = "";
	private List<Sale> eskaintzak = new ArrayList<>();

	public void bilatu() {
		BLFacade facadeBL = FacadeBean.getBusinessLogic();
		if (facadeBL == null) {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
					"Negozioaren logika ez dago eskuragarri (begiratu datu-basea)", null));
			return;
		}
		String testua = deskribapena == null ? "" : deskribapena;
		eskaintzak = facadeBL.getSalesByDescription(testua);
	}

	public String getDeskribapena() {
		return deskribapena;
	}

	public void setDeskribapena(String deskribapena) {
		this.deskribapena = deskribapena;
	}

	public List<Sale> getEskaintzak() {
		if (!saioa.isSaioaHasita() || eskaintzak == null) {
			return eskaintzak;
		}
		List<Sale> emaitza = new ArrayList<>(eskaintzak);
		emaitza.sort((a, b) -> Boolean.compare(saioa.isGogokoa(b), saioa.isGogokoa(a)));
		return emaitza;
	}
}