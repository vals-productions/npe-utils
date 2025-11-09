package com.vals.npe;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Small but handy utility class to deal with 
 * annoying NullPointer Exceptions in Java
 * applications.
 * 
 * Accelerates development and makes code cleaner.
 */
public class NpeUtils {

	/**
	 * You would want to execute some code returning a value that may potentially 
	 * fail with a NullPointerException. 
	 * 
	 * Let's say you want to get the value of:
	 * 
	 * <pre>
	 * String sku = user.getOrder().getItem().getSku();
	 * </pre>
	 * 
	 * But it is not guaranteed that all objects in the chain are
	 * always provided. 
	 * 
	 * Null pointer checks:
	 * 
	 * <pre>
	 * 
	 *  user.getAddress().getZip();
	 *  
	 *  String zip = null;
	 *  if (user != null && user.getAddress() != null) {
	 *  	zip = user.getAddress().getZip();
	 *  }
	 * </pre>
	 * 
	 * NpeUtils:
	 * 
	 * <pre>
	 * 	String zip = NpeUtils.npeSafe(() -> user.getAddress().getZip(), "NA");
	 * </pre>
	 * 
	 * This catches and ignores exceptions so it has to be ok to accept this.
	 * 
	 * Likely you might want to still manually check 
	 * and handle exceptions in high performance code that 
	 * should not create too many exception stacks or
	 * in cases where exception handling is important.
	 * 
	 * @param <T>
	 * @param supplier - value supplier
	 * @param ifNullOrNpe - value to provide if the supplier code failed with NPE or
	 * is null
	 * 
	 * @return 
	 */
    public static <T> T npeSafe(Supplier<T> supplier, T ifNullOrNpe) {
        try {
            T value = supplier.get();
            return value == null ? ifNullOrNpe : value;
        } catch (NullPointerException npe) {
            return ifNullOrNpe;
        }
    }

    /**
     * See {@link #npeSafe(Supplier, Object)} called with null as a second
     * parameter.
     * 
     * @param <T>
     * @param supplier
     * @return
     */
    public static <T> T npeSafe(Supplier<T> supplier) {
        return npeSafe(supplier, null);
    }
    

    /**
     * Same as {@link #npeSafe(Supplier, Object)} but returns 
     * null if the code failed.
     * 
     * @param <T>
     * @param supplier - value supplier
     * @return
     */
    public static <T> T thrSafe(Supplier<T> supplier) {
    	return thrSafe(supplier, null);
    }
    
    /**
     * Same as {@link #npeSafe(Supplier, Object)} but catches
     * everything.
     * 
     * @param <T>
     * @param supplier - value supplier
     * @param ifNullOrExcp - value to provide if the supplier code failed with NPE.
     * @return
     */
    public static <T> T thrSafe(Supplier<T> supplier, T ifNullOrExcp) {
        try {
            T value = supplier.get();
            return value == null ? ifNullOrExcp : value;
        } catch (Throwable t) {
            return ifNullOrExcp;
        }
    }
    
    /**
     * Makes sure input collection is not null.
     * 
     * May cause NPE:
     * <pre>
     * 	for (T item: collection) {
     * 		System.out.println(item);
     *  }
     * <pre>
     * 
     * NPE safe:
     * <pre>
     * 	for (T item: NpeUtils.emptyIfNull(collection)) {
     * 		System.out.println(item);
     *  }
     * <pre>
     * 
     * @param <T>
     * @param collection - collection
     * @return actual collection or empty collection if input
     * collection is null.
     */
    public static <T> Collection<T> emptyIfNull(Collection<T> collection) {
        return (collection == null) ? Collections.<T>emptyList() : collection;
    }

    /**
     * Makes sure input map is not null.
     */ 
    public static <K,V> Map<K, V> emptyIfNull(Map<K, V> map) {
    	// return (map == null) ? Collections.emptyMap() : map;
    	return Optional.ofNullable(map).orElse(Collections.emptyMap());
    }
    
}
