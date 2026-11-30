package eredua.bean;

import businessLogic.BLFacade;
import businessLogic.BLFacadeImplementation;
import dataAccess.HibernateDataAccess;

/**
 * Negozioaren logikaren instantzia bakarra (Singleton), bean guztiek erabiltzen dutena.
 */
public class FacadeBean {

	private static FacadeBean singleton = new FacadeBean();

	private static BLFacade facadeInterface;

	private FacadeBean() {
		try {
			facadeInterface = new BLFacadeImplementation(new HibernateDataAccess());
			facadeInterface.initializeBD();
		} catch (Throwable e) {
			System.out.println("FacadeBean: negozioaren logika sortzean errorea: " + e.getMessage());
		}
	}

	public static BLFacade getBusinessLogic() {
		return facadeInterface;
	}
}
