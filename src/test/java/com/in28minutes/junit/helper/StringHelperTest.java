package com.in28minutes.junit.helper;

import static org.junit.Assert.*;

import org.junit.jupiter.api.Test;

public class StringHelperTest {

	@Test
	public void test() {
		StringHelper helper= new StringHelper();
	
		assertEquals(helper.truncateAInFirst2Positions("AACD"),"CD");
		assertEquals(helper.truncateAInFirst2Positions("ACD"),"CD");
		
	}

}
