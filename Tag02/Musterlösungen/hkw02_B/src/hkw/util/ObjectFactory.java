package hkw.util;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class ObjectFactory {

	public ObjectFactory() {
	}

	/**
	 * Versucht, ein Objekt vom übergebenen Klassennamen
	 * mit dem default Konstruktor zu erzeugen.
	 *
	 * @param classname
	 * @return
	 */
	public Object create(String classname) {
		Object obj = null;
		try {
			Class<?> clazz = Class.forName(classname);
			Constructor<?> ctor = clazz.getConstructor();
			obj = ctor.newInstance();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InstantiationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return obj;
	}

	/**
	 * Versucht, ein Objekt vom übergebenen Klassennamen
	 * mit dem (String, int) Konstruktor zu erzeugen.
	 *
	 * @param classname
	 * @param type
	 * @param brennwert
	 * @return das erzeugte Objekt oder null, falls kein Objekt erzeugt werden konnte
	 */
	public Object create(String classname, String type, int brennwert) {
		Object obj = null;
		try {
			Class<?> clazz = Class.forName(classname);
			Constructor<?> ctor = clazz.getConstructor(String.class,int.class);
			obj = ctor.newInstance(type,brennwert);
		} catch (ClassNotFoundException e) {
			System.out.println("Object Factory reports: class "+classname+" not found");
		} catch (InstantiationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
		return obj;
	}

}
