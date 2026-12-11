/*
 * Negozioaren logikaren interfazea: bean-ek (aurkezpen geruza) erabil
 * ditzaketen eragiketa guztiak. BLFacadeImplementation klaseak inplementatzen du.
 */
package businessLogic;

import java.awt.Image;
import java.io.File;
import java.util.Date;
import java.util.List;

import domain.Iruzkina;
import domain.Sale;
import domain.Seller;
import exceptions.MustBeLaterThanTodayException;
import exceptions.ParamNullException;
import exceptions.SaleAlreadyExistException;
import exceptions.SellerAlreadyExistException;

public interface BLFacade {

	public Sale createSale(String title, String description, int status, float price, Date pubDate,
			String sellerEmail, File file)
			throws ParamNullException, MustBeLaterThanTodayException, SaleAlreadyExistException;

	public List<Sale> getSales(String desc);

	// pubDate egunean edo lehenago argitaratutakoak bakarrik
	public List<Sale> getPublishedSales(String desc, Date pubDate);

	public void initializeBD();

	public Image downloadImage(String imageName);

	// null itzultzen du email-a edo pasahitza okerrak badira
	public Seller login(String email, String password);

	public Seller register(String email, String name, String password) throws SellerAlreadyExistException;

	public Iruzkina iruzkinaGehitu(Integer saleNumber, String egilea, int puntuazioa, String testua);

	public List<Iruzkina> getIruzkinak(Integer saleNumber);

	public Seller gogokoaAldatu(String sellerEmail, Integer saleNumber);
	
	public List<Sale> getSalesByDescription(String desc);
}
