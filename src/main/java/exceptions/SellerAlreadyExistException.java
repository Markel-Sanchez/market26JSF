package exceptions;

public class SellerAlreadyExistException extends Exception {
	private static final long serialVersionUID = 1L;

	public SellerAlreadyExistException() {
		super();
	}

	/**
	 * This exception is triggered if there is already a seller with that email
	 *
	 * @param s String of the exception
	 */
	public SellerAlreadyExistException(String s) {
		super(s);
	}
}
