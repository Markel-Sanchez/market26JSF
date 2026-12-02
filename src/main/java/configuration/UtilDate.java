/*
 * Datekin lan egiteko laguntza: data bati ordua kentzen dio (00:00:00),
 * egunak konparatzean orduak eraginik ez izateko.
 */
package configuration;

import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class UtilDate {

	public static Date trim(Date date) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTimeZone(TimeZone.getTimeZone("CET"));
		calendar.setTime(date);
		calendar.set(Calendar.MILLISECOND, 0);
		calendar.set(Calendar.SECOND, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		return calendar.getTime();
	}
}
