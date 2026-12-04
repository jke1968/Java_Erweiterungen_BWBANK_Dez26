package hkw.ofen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

import hkw.brennelemente.Dose;
import hkw.brennelemente.Holz;
import hkw.brennelemente.Papier;
import hkw.global.Brennbar;
import hkw.moebel.Sofa;
import hkw.util.ObjectFactory;

public class Ofencontroller {
	private record Material(String classname, String type) { }
	private Ofen ofen;
	private HashMap<String,String> materialien;
	private ObjectFactory factory;
	public Ofencontroller() {
		factory = new ObjectFactory();
		ofen = new Ofen();
		materialien = new HashMap<String, String>();
		materialien.put("HOE", "hkw.brennelemente.Holz;Eiche");
		materialien.put("DOA", "hkw.brennelemente.Dose;Aluminium");
		materialien.put("SOC", "hkw.moebel.Sofa;Cord");
		materialien.put("MEB", "hkw.moebel.Metallschrank;Blech");
		materialien.put("DNE", "hkw.moebel.DoesNotExist;?");
	}
	public void testVerbrennen() {
		for(int i=0; i<2;i++) {
			ofen.beladen(new Dose("Blech"));
			ofen.beladen(new Holz("Birke"));
			ofen.beladen(new Holz("Kirsche"));
			ofen.beladen(new Holz("Eiche"));
			ofen.beladen(new Papier("Pappe"));
			ofen.beladen(new Sofa("Cord"));
		}
	}
	public void verbrenneInteraktiv() {
		Scanner scanner = new Scanner(System.in);
		String klassenname = "";
		String typ = "";
		while(true) {
			System.out.println("Eingabe Klassenname: ");
			klassenname = scanner.next();
			if(klassenname.equals("EXIT")) {
				break;
			}
			System.out.println("Eingabe Typ: ");
			typ = scanner.next();
			Object material = factory.create(klassenname,typ);
			if(material==null) {
				System.out.println("Objekt für Klasse "+klassenname+" konnte nicht erzeugt werden");
			} else {
				ofen.beladen(material);
			}
		}
		scanner.close();
	}
	
	private String getMaterialStringFromHashMap(String materialKey) {
		String materialString = materialien.get(materialKey);
		if (materialString != null) {
			return materialString;
		} else {
			return "";
		}
	}
	
	private Material splitMaterialString(String materialString) {
		String[] columns = materialString.split(";");
		if(columns.length!=2) {
			return new Material("","");
		} else {
			return new Material(columns[0],columns[1]);
		}
	}
	private void printMaterialkeys() {
		for(String key : materialien.keySet()) {
			System.out.println(key);
		}
		
	}
	private Material getMaterialFromMaterialKey(String materialkey) {
		String materialString = getMaterialStringFromHashMap(materialkey);
	    return splitMaterialString(materialString);
	}
	private Object getObjectFromMaterial(Material material) {
		return factory.create(material.classname,material.type);
	}
	public void verbrenneInteraktivAusHashMap() {
		Scanner scanner = new Scanner(System.in);
		String materialkey = "";
		String typ = "";
		ObjectFactory objectFactory = new ObjectFactory();
		while(true) {
			printMaterialkeys();
			System.out.println("Eingabe Materialkey: ");
			materialkey = scanner.next();
			if(materialkey.equals("EXIT")) {
				break;
			}
			Material materialdescription = getMaterialFromMaterialKey(materialkey);
			Object object = getObjectFromMaterial(materialdescription);
			if(object==null) {
				System.out.println("Objekt für Materialkey "+materialkey+" konnte nicht erzeugt werden");
			} else {
				ofen.beladen(object);
			}
			materialien.remove(materialkey);
		}
		scanner.close();
	}
	public void verbrenneSortiert() {
		ArrayList<Brennbar> listOfMaterials = new ArrayList<>();
		for(String materialkey : materialien.keySet()) {
			Material materialdescription = getMaterialFromMaterialKey(materialkey);
			Object object = getObjectFromMaterial(materialdescription);
			if(object instanceof Brennbar) {
				listOfMaterials.add((Brennbar)object);
				System.out.println("added "+object);
			}
		}
		Collections.sort(listOfMaterials, (m1,m2) -> m1.brennen()-m2.brennen() );
		System.out.println("Sorted list of matrials");
		for(Brennbar b : listOfMaterials) {
			ofen.beladen(b);
		}

//		materialien.keySet()
//			.stream()
//			.map(key -> getMaterialFromMaterialKey(key))
//			.map(material -> getObjectFromMaterial(material) )
//			// .map(o ->  o instanceof Brennbar ? (Brennbar)o : null )
//			.map(o ->  o instanceof Brennbar ? (Brennbar)o : null )
//			.forEach( o -> { if (o != null)  listOfMaterials.add(o);}   );
//
//		System.out.println("*** Verbrenne sortiert ***");
//		listOfMaterials
//			.stream()
//			.sorted()
//			.forEach(b -> ofen.beladen(b));
	}
	
}
