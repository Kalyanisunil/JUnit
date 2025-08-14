package com.in28minutes.junit.helper;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

public class StringHelperTest {
	StringHelper helper= new StringHelper();
	@Test
	public void testtruncateAInFirst2Positions() {
		
	
		assertEquals(helper.truncateAInFirst2Positions("AACD"),"CD");
		assertEquals(helper.truncateAInFirst2Positions("ACD"),"CD");
		
	}
	
	@Test
	public void testareFirstAndLastTwoCharactersTheSame_basicNegative_Scenario()
	{
		assertFalse(helper.areFirstAndLastTwoCharactersTheSame("ABCD"));
	}
	

}
