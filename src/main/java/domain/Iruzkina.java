/*
 * Iruzkina domeinu-klasea (JPA entitatea): datu-baseko Iruzkina taula.
 * Erabiltzaile batek eskaintza bati jartzen dion balorazioa (1-5) eta testua.
 */
package domain;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@SuppressWarnings("serial")
@Entity
public class Iruzkina implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String egilea;
	private int puntuazioa;
	private String testua;
	private Date data;

	// Eskaintza batek iruzkin asko izan ditzake (1:N), baina iruzkin bakoitza eskaintza
	// batena da. Erlazioa hemen bakarrik dago; eskaintza baten iruzkinak JPQL bidez lortzen dira
	@ManyToOne(targetEntity = Sale.class, fetch = FetchType.EAGER)
	private Sale sale;

	public Iruzkina() {
	}

	public Iruzkina(String egilea, int puntuazioa, String testua, Date data, Sale sale) {
		this.egilea = egilea;
		this.puntuazioa = puntuazioa;
		this.testua = testua;
		this.data = data;
		this.sale = sale;
	}

	public Integer getId() {
		return id;
	}

	public String getEgilea() {
		return egilea;
	}

	public void setEgilea(String egilea) {
		this.egilea = egilea;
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

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public Sale getSale() {
		return sale;
	}

	public void setSale(Sale sale) {
		this.sale = sale;
	}

	// Puntuazioa izarretan: 3 -> ★★★☆☆
	public String getIzarrak() {
		return "★".repeat(puntuazioa) + "☆".repeat(5 - puntuazioa);
	}

	public String toString() {
		return id + ";" + egilea + ";" + puntuazioa;
	}
}
