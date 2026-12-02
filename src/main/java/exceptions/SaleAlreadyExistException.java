/*
 * Salbuespena: saltzaileak badu izenburu bereko eskaintza bat.
 */
package exceptions;

public class SaleAlreadyExistException extends Exception {
	private static final long serialVersionUID = 1L;

	public SaleAlreadyExistException(String s) {
		super(s);
	}
}
