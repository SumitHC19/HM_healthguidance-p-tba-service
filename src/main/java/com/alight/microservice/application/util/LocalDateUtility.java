package com.alight.microservice.application.util;


import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.Locale;

import com.alight.asg.IntegrationException;
import com.alight.asg.IntegrationExceptionConstants;
import org.springframework.util.ObjectUtils;

public final class LocalDateUtility {

	public static LocalDate getLocalDate(Date aDate) {

		/*
		 * Date to LocalDate conversion borrowed from here:
		 * https://stackoverflow.com/questions/21242110/convert-java-util-date-
		 * to-java-time-localdate
		 */
		LocalDate localDate;
		localDate = null;

		if (!ObjectUtils.isEmpty(aDate)) {

			Instant instant;
			instant = aDate.toInstant();

			ZonedDateTime zonedDateTime;
			zonedDateTime = instant.atZone(ZoneId.systemDefault());

			localDate = zonedDateTime.toLocalDate();

		}

		return localDate;

	}

	public static LocalDate getLocalDate(String aDateString) throws ParseException {

		/*
		 * Date in String format of yyyy-mm-dd to LocalDate conversion.
		 */
		LocalDate localDate;
		localDate = null;

		if (!ObjectUtils.isEmpty(aDateString)) {

			DateFormat format = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
			Date date = format.parse(aDateString);

			localDate = LocalDateUtility.getLocalDate(date);

		}

		return localDate;

	}

	/**
	 * method will check date exists within the range
	 * 
	 * @param effectiveDt
	 * @param coverageBeginDate
	 * @param coverageEndDate
	 * @return
	 */
	public static boolean checkIfEfDtWithinRange(Date efDt, Date effectiveBeginDate, Date effectiveEndDate) {
		return (efDt.after(effectiveBeginDate) && efDt.before(effectiveEndDate))
				|| (efDt.equals(effectiveBeginDate) || efDt.equals(effectiveEndDate));
	}

	/**
	 * convert string to date in yyyy-MM-dd
	 * 
	 * @param date
	 * @return
	 * @throws IntegrationException
	 */
	public static Date formatStringToDate(String date) throws IntegrationException {
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
		try {
			return df.parse(date);
		} catch (ParseException e) {
			throw new IntegrationException(IntegrationExceptionConstants.GENERAL_API_ERR_MSG);
		}
	}

	/**
	 * method to check passed date
	 * 
	 * @param date
	 * @return
	 */
	public static boolean isDateValid(String date) {
		if (ObjectUtils.isEmpty(date) || !date.matches("\\d{4}-[01]\\d-[0-3]\\d"))
			return false;
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
		df.setLenient(false);
		try {
			df.parse(date);
			return true;
		} catch (ParseException ex) {
			return false;
		}
	}

	public static String formatDateToString(Date d) {
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
		return df.format(d);

	}
}