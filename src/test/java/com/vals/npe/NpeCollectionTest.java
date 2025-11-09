package com.vals.npe;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

/**
 * Java collection related tests
 */
class NpeCollectionTest {

	/**
	 * Collection from unknown source 
	 * 
	 * @return
	 */
	List<String> getCollection() {
		return null;
	}
	
	/**
	 * Map from unknown source
	 * 
	 * @return
	 */
	Map<String, String> getMap() {
		return null;
	}
	
	@Test
	public void testEmpyCollectionThrown() {
		List<String> collection = getCollection();
		Throwable throwable = null;
		try {
			for (String str: collection) {
				System.out.println("string: " + str);
			}
		} catch (NullPointerException npe) {
			throwable = npe;
		}
		assertNotEquals(throwable, null);
	}
	
	@Test
	public void testEmpyCollectionNotThrown() {
		List<String> collection = getCollection();
		Throwable throwable = null;
		try {
			for (String str: NpeUtils.emptyIfNull(collection)) {
				System.out.println("string: " + str);
			}
		} catch (NullPointerException npe) {
			throwable = npe;
		}
		assertEquals(throwable, null);
	}

	@Test
	public void testEmptyMapThrown() {
		Map<String, String> map = getMap();
		Throwable throwable = null;
		try {
			for (String str: map.keySet()) {
				System.out.println("string: " + str);
			}
		} catch (NullPointerException npe) {
			throwable = npe;
		}
		assertNotEquals(throwable, null);
	}
	
	@Test
	public void testEmptyMapNotThrown() {
		Map<String, String> map = getMap();
		Throwable throwable = null;
		try {
			for (String str: NpeUtils.emptyIfNull(map).keySet()) {
				System.out.println("string: " + str);
			}
		} catch (NullPointerException npe) {
			throwable = npe;
		}
		assertEquals(throwable, null);
	}
	
}
