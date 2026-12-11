/*
 * Negozioaren logikaren inplementazioa. Eragiketa bakoitza datuen atzipen
 * klaseari (HibernateDataAccess) pasatzen dio; objectDB-ren DataAccess-en ordez.
 */
package businessLogic;

import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;

import javax.imageio.ImageIO;

import dataAccess.HibernateDataAccess;
import domain.Iruzkina;
import domain.Sale;
import domain.Seller;
import exceptions.MustBeLaterThanTodayException;
import exceptions.ParamNullException;
import exceptions.SaleAlreadyExistException;
import exceptions.SellerAlreadyExistException;

public class BLFacadeImplementation implements BLFacade {

	private HibernateDataAccess dbManager;

	public BLFacadeImplementation(HibernateDataAccess da) {
		dbManager = da;
	}

	public Sale createSale(String title, String description, int status, float price, Date pubDate,
			String sellerEmail, File file)
			throws ParamNullException, MustBeLaterThanTodayException, SaleAlreadyExistException {
		return dbManager.createSale(title, description, status, price, pubDate, sellerEmail, file);
	}

	public List<Sale> getSales(String desc) {
		return dbManager.getSales(desc);
	}

	public List<Sale> getPublishedSales(String desc, Date pubDate) {
		return dbManager.getPublishedSales(desc, pubDate);
	}

	public void initializeBD() {
		dbManager.initializeDB();
	}

	public Image downloadImage(String imageName) {
		try {
			return ImageIO.read(new File("src/main/resources/images/" + imageName));
		} catch (IOException e) {
			return null;
		}
	}

	public Seller login(String email, String password) {
		return dbManager.login(email, password);
	}

	public Seller register(String email, String name, String password) throws SellerAlreadyExistException {
		return dbManager.register(email, name, password);
	}

	public Iruzkina iruzkinaGehitu(Integer saleNumber, String egilea, int puntuazioa, String testua) {
		return dbManager.iruzkinaGehitu(saleNumber, egilea, puntuazioa, testua);
	}

	public List<Iruzkina> getIruzkinak(Integer saleNumber) {
		return dbManager.getIruzkinak(saleNumber);
	}

	public Seller gogokoaAldatu(String sellerEmail, Integer saleNumber) {
		return dbManager.gogokoaAldatu(sellerEmail, saleNumber);
	}
	
	public List<Sale> getSalesByDescription(String desc){
		return dbManager.getSalesByDescription(desc);
	}
}
