/*
 * Produktuen egoeren izenak. Sale klaseak zenbaki bat gordetzen du (0..3) eta
 * klase honek izena ematen dio, bai zerrendarako bai eskaintza erakusteko.
 */
package eredua.bean;

import java.util.ArrayList;
import java.util.List;

import jakarta.faces.model.SelectItem;

public class Egoerak {

	private static final String[] IZENAK = { "Berria", "Oso ona", "Egokia", "Oso zaharra" };

	public static String izena(int egoera) {
		if (egoera < 0 || egoera >= IZENAK.length)
			return "?";
		return IZENAK[egoera];
	}

	// SelectItem(balioa, testua): zerrendan izena ikusten da, baina bean-era zenbakia iristen da
	public static List<SelectItem> aukerak() {
		List<SelectItem> aukerak = new ArrayList<>();
		for (int i = 0; i < IZENAK.length; i++)
			aukerak.add(new SelectItem(i, IZENAK[i]));
		return aukerak;
	}
}
