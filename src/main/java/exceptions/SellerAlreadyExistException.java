/*
 * Salbuespena: erregistratzean, email hori duen saltzaile bat badago.
 */
package exceptions;

public class SellerAlreadyExistException extends Exception {
	private static final long serialVersionUID = 1L;

	public SellerAlreadyExistException(String s) {
		super(s);
	}
}
