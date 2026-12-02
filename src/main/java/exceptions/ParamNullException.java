/*
 * Salbuespena: eskaintza sortzeko derrigorrezko daturen bat falta da.
 */
package exceptions;

public class ParamNullException extends Exception {
	private static final long serialVersionUID = 1L;

	public ParamNullException(String s) {
		super(s);
	}
}
