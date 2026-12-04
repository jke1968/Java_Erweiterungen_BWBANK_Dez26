package hkw.util;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class ObjectFactory {

	public Object create(String klassenname, String typ) {
		Object object = null;
		try {
			Class<?> clazz = Class.forName(klassenname);
			Constructor<?> constructor = clazz.getDeclaredConstructor(String.class);
			object =  constructor.newInstance(typ);
		} catch (ClassNotFoundException e) {
			System.out.println("ObjectFactory reports: cannot create object for class '"+klassenname+"'");
			// e.printStackTrace();
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
		} catch (SecurityException e) {
			e.printStackTrace();
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			e.printStackTrace();
		}
		return object;
	}
	public Object create(String klassenname) {
		Object object = null;
		try {
			Class<?> clazz = Class.forName(klassenname);
			Constructor<?> constructor = clazz.getDeclaredConstructor();
			object =  constructor.newInstance();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
		} catch (SecurityException e) {
			e.printStackTrace();
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			e.printStackTrace();
		}
		return object;
	}



}
