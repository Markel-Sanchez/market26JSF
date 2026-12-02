/*
 * "Eskaintza Sortu" erabilpen kasuaren bean-a (EskaintzaSortu.xhtml): formularioaren
 * datuak eta argazkia jaso, eta negozioaren logikari deitzen dio eskaintza sortzeko.
 */
package eredua.bean;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.imageio.ImageIO;

import businessLogic.BLFacade;
import configuration.UtilDate;
import domain.Sale;
import exceptions.MustBeLaterThanTodayException;
import exceptions.ParamNullException;
import exceptions.SaleAlreadyExistException;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.model.SelectItem;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.Part;

@Named("sortu")
@SessionScoped
public class SortuEskaintzaBean implements Serializable {
	private static final long serialVersionUID = 1L;

	// CDI-k saioko SaioaBean bera ematen digu (new egin gabe): horrela dakigu
	// zein saltzailek hasi duen saioa
	@Inject
	private SaioaBean saioa;

	private String titulua;
	private String deskripzioa;
	private Float prezioa;
	private int egoera;
	private Date data = getGaur();
	// Part: h:inputFile-tik igotako fitxategia. transient: ez da saioarekin gordetzen
	private transient Part argazkia;

	public String sortu() {
		FacesContext context = FacesContext.getCurrentInstance();
		BLFacade facadeBL = FacadeBean.getBusinessLogic();
		if (facadeBL == null) {
			errorea(context, "Negozioaren logika ez dago eskuragarri (begiratu datu-basea)");
			return null;
		}
		// Orri hau URLa idatzita ere ireki daiteke, beraz hemen ere egiaztatzen da
		if (!saioa.isSaioaHasita()) {
			errorea(context, "Saioa hasi behar duzu eskaintza bat sortzeko");
			return null;
		}

		File fitxategia = null;
		try {
			fitxategia = gordeArgazkia();
			Sale sale = facadeBL.createSale(titulua, deskripzioa, egoera, prezioa, UtilDate.trim(data),
					saioa.getSaltzailea().getEmail(), fitxategia);
			if (sale == null) {
				errorea(context, "Ezin izan da eskaintza sortu: saltzailea ez da existitzen");
				return null;
			}
			context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, sortutaMezua(sale), null));
			garbitu();
		} catch (ParamNullException e) {
			errorea(context, "Datu guztiak bete behar dira");
		} catch (MustBeLaterThanTodayException e) {
			errorea(context, "Argitarapen eguna ezin da gaur baino lehenagokoa izan");
		} catch (SaleAlreadyExistException e) {
			errorea(context, "Badago izenburu bereko eskaintza bat saltzaile honentzat");
		} catch (IOException e) {
			errorea(context, "Ezin izan da argazkia igo: fitxategiak irudi bat izan behar du");
		} finally {
			// Aldi baterako kopia ezabatu (Sale klaseak dagoeneko images karpetan gorde du)
			if (fitxategia != null)
				fitxategia.delete();
		}
		return null;
	}

	// Negozioaren logikak File bat behar du, baina nabigatzailetik Part bat iristen da.
	// Horregatik argazkia aldi baterako karpeta batean gordetzen da, jatorrizko izenarekin.
	private File gordeArgazkia() throws IOException {
		if (argazkia == null || argazkia.getSize() == 0)
			return null;
		Files.createDirectories(Path.of("src/main/resources/images"));
		String izena = new File(argazkia.getSubmittedFileName()).getName();
		Path helburua = Files.createTempDirectory("marketjsf").resolve(izena);
		try (InputStream in = argazkia.getInputStream()) {
			Files.copy(in, helburua, StandardCopyOption.REPLACE_EXISTING);
		}
		File fitxategia = helburua.toFile();
		// ImageIO.read-ek null itzultzen du fitxategia irudi bat ez bada
		if (ImageIO.read(fitxategia) == null) {
			fitxategia.delete();
			throw new IOException("fitxategia ez da irudi bat");
		}
		return fitxategia;
	}

	private void errorea(FacesContext context, String mezua) {
		context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, mezua, null));
	}

	// Etorkizuneko data badu, Eskaintzak Kontsultatu-n ez da agertuko egun horretara arte
	private String sortutaMezua(Sale sale) {
		Date argitarapena = sale.getPublicationDate();
		if (argitarapena != null && argitarapena.after(getGaur())) {
			String eguna = new SimpleDateFormat("yyyy/MM/dd").format(argitarapena);
			return "Eskaintza sortuta. " + eguna + " egunean argitaratuko da (orduan agertuko da eskaintzetan)";
		}
		return "Eskaintza sortuta eta argitaratuta";
	}

	public String itxi() {
		garbitu();
		return "saltzaileHasiera";
	}

	private void garbitu() {
		titulua = null;
		deskripzioa = null;
		prezioa = null;
		egoera = 0;
		data = getGaur();
		argazkia = null;
	}

	public List<SelectItem> getEgoerak() {
		return Egoerak.aukerak();
	}

	public Date getGaur() {
		return UtilDate.trim(new Date());
	}

	public String getTitulua() {
		return titulua;
	}

	public void setTitulua(String titulua) {
		this.titulua = titulua;
	}

	public String getDeskripzioa() {
		return deskripzioa;
	}

	public void setDeskripzioa(String deskripzioa) {
		this.deskripzioa = deskripzioa;
	}

	public Float getPrezioa() {
		return prezioa;
	}

	public void setPrezioa(Float prezioa) {
		this.prezioa = prezioa;
	}

	public int getEgoera() {
		return egoera;
	}

	public void setEgoera(int egoera) {
		this.egoera = egoera;
	}

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public Part getArgazkia() {
		return argazkia;
	}

	public void setArgazkia(Part argazkia) {
		this.argazkia = argazkia;
	}
}
