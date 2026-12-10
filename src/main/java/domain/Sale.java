/*
 * Eskaintza domeinu-klasea (JPA entitatea): datu-baseko Sale taula.
 * Saltzaile batek salgai jartzen duen produktua da, argazki batekin (aukerakoa).
 */
package domain;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.Date;

import javax.imageio.ImageIO;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@SuppressWarnings("serial")
@Entity
public class Sale implements Serializable {

	// IDENTITY: datu-baseak ematen du zenbakia automatikoki (1, 2, 3...)
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer saleNumber;
	private String title;
	private String description;
	private int status;
	private float price;
	private Date pubDate;
	private String fileName;

	// Erlazioaren "jabea": Sale taulan saltzailearen email-a gordetzen da (gako arrotza)
	@ManyToOne(targetEntity = Seller.class, fetch = FetchType.EAGER)
	private Seller seller;

	public Sale() {
	}

	public Sale(String title, String description, int status, float price, Date pubDate, File file, Seller seller) {
		this.title = title;
		this.description = description;
		this.status = status;
		this.price = price;
		this.pubDate = pubDate;
		this.seller = seller;
		// Datu-basean argazkiaren izena bakarrik gordetzen da; irudia bera
		// images karpetan kopiatzen da (IrudiServlet-ek handik erakusten du)
		if (file != null) {
			this.fileName = file.getName();
			try {
				BufferedImage irudia = ImageIO.read(file);
				ImageIO.write(irudia, "png", new File("src/main/resources/images/" + file.getName()));
			} catch (IOException ex) {
				System.out.println("Errorea argazkia gordetzean: " + ex.getMessage());
			}
		}
	}

	public Integer getSaleNumber() {
		return saleNumber;
	}

	public void setSaleNumber(Integer saleNumber) {
		this.saleNumber = saleNumber;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public float getPrice() {
		return price;
	}

	public void setPrice(float price) {
		this.price = price;
	}

	public Date getPublicationDate() {
		return pubDate;
	}

	public void setPublicationDate(Date publicationDate) {
		this.pubDate = publicationDate;
	}

	public Seller getSeller() {
		return seller;
	}

	public void setSeller(Seller seller) {
		this.seller = seller;
	}

	public String getFile() {
		return fileName;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof Sale))
			return false;
		Sale other = (Sale) obj;
		return saleNumber != null && saleNumber.equals(other.saleNumber);
	}

	@Override
	public int hashCode() {
		return saleNumber != null ? saleNumber.hashCode() : 0;
	}

	public String toString() {
		return saleNumber + ";" + title + ";" + price;
	}
}
