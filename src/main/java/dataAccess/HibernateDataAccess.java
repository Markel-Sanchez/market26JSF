package dataAccess;

import java.io.File;
import java.util.Date;
import java.util.List;

import configuration.UtilDate;
import domain.Sale;
import domain.Seller;
import eredua.JPAUtil;
import exceptions.MustBeLaterThanTodayException;
import exceptions.ParamNullException;
import exceptions.SaleAlreadyExistException;
import exceptions.SellerAlreadyExistException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;

/**
 * Datuen atzipena Hibernate eta MariaDB erabiliz.
 */
public class HibernateDataAccess {

	/**
	 * Datu-basea hasieratzen du saltzaile eta eskaintza batzuekin, hutsik badago.
	 */
	public void initializeDB() {
		EntityManager em = JPAUtil.getEntityManager();
		try {
			em.getTransaction().begin();
			List<Seller> saltzaileak = em.createQuery("from Seller", Seller.class).getResultList();
			if (saltzaileak.isEmpty()) {
				Seller seller1 = new Seller("seller1@gmail.com", "Aitor Fernandez", "123");
				Seller seller2 = new Seller("seller22@gmail.com", "Ane Gaztañaga", "123");
				Seller seller3 = new Seller("seller3@gmail.com", "Test Seller", "123");

				Date today = UtilDate.trim(new Date());

				seller1.addSale("futbol baloia", "oso polita, gutxi erabilita", 2, 10, today, null);
				seller1.addSale("salomon mendiko botak", "44 zenbakia, 3 ateraldi", 2, 20, today, null);
				seller1.addSale("samsung 42\" telebista", "berria, erabili gabe", 1, 175, today, null);

				seller2.addSale("imac 27", "7 urte, dena ondo dabil", 1, 200, today, null);
				seller2.addSale("iphone 17", "oso gutxi erabilita", 2, 400, today, null);
				seller2.addSale("orbea mendiko bizikleta", "29\" 10 urte, mantenua behar du", 3, 225, today, null);
				seller2.addSale("polar kilor erlojua", "Vantage M, ondo dago", 3, 30, today, null);

				seller3.addSale("sukaldeko mahaia", "1.8*0.8, 4 aulkiekin. Prezio finkoa", 3, 45, today, null);

				em.persist(seller1);
				em.persist(seller2);
				em.persist(seller3);
				System.out.println("Datu-basea hasieratuta");
			}
			em.getTransaction().commit();
		} catch (Exception e) {
			if (em.getTransaction().isActive())
				em.getTransaction().rollback();
			System.out.println("Errorea datu-basea hasieratzean: " + e.getMessage());
		} finally {
			em.close();
		}
	}

	/**
	 * Eskaintza bat sortu eta saltzaileari gehitzen dio.
	 *
	 * @return sortutako eskaintza, edo null saltzailea existitzen ez bada
	 */
	public Sale createSale(String title, String description, int status, float price, Date pubDate,
			String sellerEmail, File file)
			throws ParamNullException, MustBeLaterThanTodayException, SaleAlreadyExistException {
		System.out.println(">> HibernateDataAccess: createSale=> title= " + title + " seller=" + sellerEmail);
		if (title == null || description == null || pubDate == null || sellerEmail == null)
			throw new ParamNullException("Datu guztiak bete behar dira");
		if (pubDate.before(UtilDate.trim(new Date())))
			throw new MustBeLaterThanTodayException("Data ezin da gaur baino lehenagokoa izan");

		EntityManager em = JPAUtil.getEntityManager();
		try {
			em.getTransaction().begin();
			Seller seller = em.find(Seller.class, sellerEmail);
			if (seller == null) {
				em.getTransaction().commit();
				return null;
			}
			if (seller.doesSaleExists(title)) {
				em.getTransaction().commit();
				throw new SaleAlreadyExistException("Eskaintza hori badago saltzaile honentzat");
			}
			Sale sale = seller.addSale(title, description, status, price, pubDate, file);
			em.persist(sale);
			em.getTransaction().commit();
			return sale;
		} catch (RuntimeException e) {
			if (em.getTransaction().isActive())
				em.getTransaction().rollback();
			throw e;
		} finally {
			em.close();
		}
	}

	/**
	 * Izenburuan desc testua duten eskaintza guztiak itzultzen ditu.
	 */
	public List<Sale> getSales(String desc) {
		EntityManager em = JPAUtil.getEntityManager();
		try {
			em.getTransaction().begin();
			TypedQuery<Sale> q = em.createQuery("select s from Sale s where s.title like :desc", Sale.class);
			q.setParameter("desc", "%" + desc + "%");
			List<Sale> result = q.getResultList();
			em.getTransaction().commit();
			return result;
		} catch (RuntimeException e) {
			if (em.getTransaction().isActive())
				em.getTransaction().rollback();
			throw e;
		} finally {
			em.close();
		}
	}

	/**
	 * Izenburuan desc testua duten eta pubDate egunean edo lehenago argitaratutako
	 * eskaintzak itzultzen ditu.
	 */
	public List<Sale> getPublishedSales(String desc, Date pubDate) {
		EntityManager em = JPAUtil.getEntityManager();
		try {
			em.getTransaction().begin();
			TypedQuery<Sale> q = em.createQuery(
					"select s from Sale s where s.title like :desc and s.pubDate <= :data", Sale.class);
			q.setParameter("desc", "%" + desc + "%");
			q.setParameter("data", pubDate);
			List<Sale> result = q.getResultList();
			em.getTransaction().commit();
			return result;
		} catch (RuntimeException e) {
			if (em.getTransaction().isActive())
				em.getTransaction().rollback();
			throw e;
		} finally {
			em.close();
		}
	}

	/**
	 * Email eta pasahitz horiek dituen saltzailea itzultzen du.
	 *
	 * @return saltzailea, edo null ez badago
	 */
	public Seller login(String email, String password) {
		EntityManager em = JPAUtil.getEntityManager();
		Seller result = null;
		try {
			em.getTransaction().begin();
			TypedQuery<Seller> q = em.createQuery(
					"select s from Seller s where s.email = :email and s.password = :password", Seller.class);
			q.setParameter("email", email);
			q.setParameter("password", password);
			result = q.getSingleResult();
			em.getTransaction().commit();
		} catch (NoResultException empty) {
			result = null;
		} catch (Exception e) {
			if (em.getTransaction().isActive())
				em.getTransaction().rollback();
			result = null;
			System.out.println("Errorea saltzailea berreskuratzean: " + e.getMessage());
		} finally {
			em.close();
		}
		return result;
	}

	/**
	 * Saltzaile berri bat gordetzen du datu-basean.
	 *
	 * @throws SellerAlreadyExistException email hori duen saltzaile bat badago
	 */
	public Seller register(String email, String name, String password) throws SellerAlreadyExistException {
		EntityManager em = JPAUtil.getEntityManager();
		try {
			em.getTransaction().begin();
			if (em.find(Seller.class, email) != null) {
				em.getTransaction().commit();
				throw new SellerAlreadyExistException("Email hori duen saltzaile bat badago");
			}
			Seller seller = new Seller(email, name, password);
			em.persist(seller);
			em.getTransaction().commit();
			return seller;
		} catch (RuntimeException e) {
			if (em.getTransaction().isActive())
				em.getTransaction().rollback();
			throw e;
		} finally {
			em.close();
		}
	}
}
