package businessLogic;

import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.List;

import javax.imageio.ImageIO;

import dataAccess.HibernateDataAccess;
import domain.Sale;
import domain.Seller;
import exceptions.MustBeLaterThanTodayException;
import exceptions.ParamNullException;
import exceptions.SaleAlreadyExistException;
import exceptions.SellerAlreadyExistException;

/**
 * It implements the business logic using Hibernate (HibernateDataAccess).
 */
public class BLFacadeImplementation implements BLFacade {

	private static final String basePath = "src/main/resources/images/";

	HibernateDataAccess dbManager;

	public BLFacadeImplementation() {
		System.out.println("Creating BLFacadeImplementation instance");
		dbManager = new HibernateDataAccess();
	}

	public BLFacadeImplementation(HibernateDataAccess da) {
		System.out.println("Creating BLFacadeImplementation instance with DataAccess parameter");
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
		File image = new File(basePath + imageName);
		try {
			return ImageIO.read(image);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null;
	}

	public Seller login(String email, String password) {
		return dbManager.login(email, password);
	}

	public Seller register(String email, String name, String password) throws SellerAlreadyExistException {
		return dbManager.register(email, name, password);
	}
}
