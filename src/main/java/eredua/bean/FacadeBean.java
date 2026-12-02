/*
 * Negozioaren logikarako sarbidea bean guztientzat. Ez da JSF bean bat (ez du
 * @Named): bean-ek FacadeBean.getBusinessLogic() deitzen dute zuzenean.
 */
package eredua.bean;

import businessLogic.BLFacade;
import businessLogic.BLFacadeImplementation;
import dataAccess.HibernateDataAccess;

public class FacadeBean {

	// Singleton patroia: klasea kargatzean instantzia bakarra sortzen da, eta bean
	// guztiek negozioaren logika bera (eta datu-basearekiko konexio bera) partekatzen dute.
	private static FacadeBean singleton = new FacadeBean();

	private static BLFacade facadeInterface;

	private FacadeBean() {
		try {
			facadeInterface = new BLFacadeImplementation(new HibernateDataAccess());
			facadeInterface.initializeBD();
		} catch (Throwable e) {
			// Datu-basera konektatu ezin bada, facadeInterface null geratzen da eta
			// bean-ek errore-mezu bat erakusten dute
			System.out.println("FacadeBean: negozioaren logika sortzean errorea: " + e.getMessage());
		}
	}

	public static BLFacade getBusinessLogic() {
		return facadeInterface;
	}
}
