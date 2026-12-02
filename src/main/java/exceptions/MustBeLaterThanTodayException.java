/*
 * Salbuespena: eskaintzaren argitarapen eguna gaur baino lehenagokoa da.
 */
package exceptions;

public class MustBeLaterThanTodayException extends Exception {
	private static final long serialVersionUID = 1L;

	public MustBeLaterThanTodayException(String s) {
		super(s);
	}
}
