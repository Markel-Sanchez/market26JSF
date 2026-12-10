/*
 * Saltzailea domeinu-klasea (JPA entitatea): datu-baseko Seller taula.
 * Saltzaile bakoitzak bere eskaintzen (Sale) zerrenda du.
 */
package domain;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

@Entity
public class Seller implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	private String email;
	private String name;
	private String password;

	// Asoziazio bikoa: mappedBy-k esaten du Sale klaseko "seller" atributuak gordetzen
	// duela erlazioa (Sale taulako gako arrotza), eta ez dela beste taula bat sortzen.
	// EAGER: saltzailea kargatzean bere eskaintzak ere kargatzen dira.
	// PERSIST: saltzailea gordetzean bere eskaintza berriak ere gordetzen dira.
	@OneToMany(targetEntity = Sale.class, mappedBy = "seller", fetch = FetchType.EAGER, cascade = CascadeType.PERSIST)
	private List<Sale> sales = new ArrayList<Sale>();

	// Erabiltzailearen produktu gogokoen zerrenda
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(name = "gogokoak")
	private List<Sale> gogokoak = new ArrayList<Sale>();

	// Hibernatek eraikitzaile hutsa behar du objektuak datu-basetik sortzeko
	public Seller() {
	}

	public Seller(String email, String name, String password) {
		this.email = email;
		this.name = name;
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Sale addSale(String title, String description, int status, float price, Date pubDate, File file) {
		Sale sale = new Sale(title, description, status, price, pubDate, file, this);
		sales.add(sale);
		return sale;
	}

	public boolean doesSaleExists(String title) {
		for (Sale s : sales)
			if (s.getTitle().equals(title))
				return true;
		return false;
	}

	public List<Sale> getGogokoak() {
		return gogokoak;
	}

	public void setGogokoak(List<Sale> gogokoak) {
		this.gogokoak = gogokoak;
	}

	public boolean isGogokoa(Sale sale) {
		if (sale == null || sale.getSaleNumber() == null || gogokoak == null)
			return false;
		for (Sale s : gogokoak)
			if (sale.getSaleNumber().equals(s.getSaleNumber()))
				return true;
		return false;
	}

	public void gehituGogokoa(Sale sale) {
		if (!isGogokoa(sale))
			gogokoak.add(sale);
	}

	public void kenduGogokoa(Sale sale) {
		if (sale == null || sale.getSaleNumber() == null || gogokoak == null)
			return;
		gogokoak.removeIf(s -> sale.getSaleNumber().equals(s.getSaleNumber()));
	}

	public String toString() {
		return email + ";" + name;
	}
}
