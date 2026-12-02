/*
 * Eskaintzen argazkiak nabigatzaileari bidaltzen dizkion servlet-a (/irudiak/izena).
 * Argazkiak ez daude web aplikazioaren barruan, src/main/resources/images karpetan baizik.
 */
package eredua;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// EskaintzaIkusi.xhtml-ko h:graphicImage-k /irudiak/argazkia.png eskatzen du;
// URL hori servlet honek erantzuten du, fitxategia irakurri eta bidaliz.
@WebServlet("/irudiak/*")
public class IrudiServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		if (req.getPathInfo() == null) {
			resp.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}
		// getName(): fitxategiaren izena bakarrik hartu ("../" bezalako bideak ekiditeko)
		String izena = new File(req.getPathInfo()).getName();
		File fitxategia = new File("src/main/resources/images/", izena);
		if (!fitxategia.isFile()) {
			resp.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}
		resp.setContentType("image/png");
		Files.copy(fitxategia.toPath(), resp.getOutputStream());
	}
}
