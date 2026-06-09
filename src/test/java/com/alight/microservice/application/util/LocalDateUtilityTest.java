package com.alight.microservice.application.util;

import com.alight.asg.IntegrationException;
import com.alight.asg.IntegrationExceptionConstants;
import com.alight.microservice.application.util.LocalDateUtility;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.util.ObjectUtils;
import java.text.ParseException;
import java.time.LocalDate;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

public class LocalDateUtilityTest {

	@Test
	void testGetLocalDateFromDate_valid() {
		Date date = new Date(1640995200000L); // 2022-01-01 UTC
		LocalDate expected = LocalDate.of(2022, 1, 1);
		assertEquals(expected, LocalDateUtility.getLocalDate(date));
	}

	@Test
	void testGetLocalDateFromDate_null() {
		assertNull(LocalDateUtility.getLocalDate((Date)null));
	}

	@Test
	void testGetLocalDateFromString_valid() throws ParseException {
		String dateStr = "2022-01-01";
		LocalDate expected = LocalDate.of(2022, 1, 1);
		assertEquals(expected, LocalDateUtility.getLocalDate(dateStr));
	}

	@Test
	void testGetLocalDateFromString_null() throws ParseException {
		assertNull(LocalDateUtility.getLocalDate((String) null));
	}

	@Test
	void testGetLocalDateFromString_empty() throws ParseException {
		assertNull(LocalDateUtility.getLocalDate(""));
	}

	@Test
	void testCheckIfEfDtWithinRange_withinRange() throws ParseException {
		Date begin = new Date(1640995200000L); // 2022-01-01
		Date end = new Date(1643673600000L);   // 2022-02-01
		Date efDt = new Date(1642204800000L);  // 2022-01-15
		assertTrue(LocalDateUtility.checkIfEfDtWithinRange(efDt, begin, end));
	}

	@Test
	void testCheckIfEfDtWithinRange_equalsBegin() throws ParseException {
		Date begin = new Date(1640995200000L); // 2022-01-01
		Date end = new Date(1643673600000L);   // 2022-02-01
		Date efDt = new Date(1640995200000L);  // 2022-01-01
		assertTrue(LocalDateUtility.checkIfEfDtWithinRange(efDt, begin, end));
	}

	@Test
	void testCheckIfEfDtWithinRange_equalsEnd() throws ParseException {
		Date begin = new Date(1640995200000L); // 2022-01-01
		Date end = new Date(1643673600000L);   // 2022-02-01
		Date efDt = new Date(1643673600000L);  // 2022-02-01
		assertTrue(LocalDateUtility.checkIfEfDtWithinRange(efDt, begin, end));
	}

	@Test
	void testCheckIfEfDtWithinRange_beforeRange() throws ParseException {
		Date begin = new Date(1640995200000L); // 2022-01-01
		Date end = new Date(1643673600000L);   // 2022-02-01
		Date efDt = new Date(1640908800000L);  // 2021-12-31
		assertFalse(LocalDateUtility.checkIfEfDtWithinRange(efDt, begin, end));
	}

	@Test
	void testCheckIfEfDtWithinRange_afterRange() throws ParseException {
		Date begin = new Date(1640995200000L); // 2022-01-01
		Date end = new Date(1643673600000L);   // 2022-02-01
		Date efDt = new Date(1643760000000L);  // 2022-02-02
		assertFalse(LocalDateUtility.checkIfEfDtWithinRange(efDt, begin, end));
	}

	

	@Test
	void testIsDateValid_valid() {
		assertTrue(LocalDateUtility.isDateValid("2022-01-01"));
	}

	@Test
	void testIsDateValid_invalidFormat() {
		assertFalse(LocalDateUtility.isDateValid("01-01-2022"));
	}

	@Test
	void testIsDateValid_invalidDate() {
		assertFalse(LocalDateUtility.isDateValid("2022-02-30")); // Feb 30 does not exist
	}

	@Test
	void testIsDateValid_null() {
		assertFalse(LocalDateUtility.isDateValid(null));
	}

	@Test
	void testIsDateValid_empty() {
		assertFalse(LocalDateUtility.isDateValid(""));
	}

	@Test
	void testFormatDateToString_valid() {
		Date date = new Date(1640995200000L); // 2022-01-01
		assertEquals("2022-01-01", LocalDateUtility.formatDateToString(date));
	}
}
