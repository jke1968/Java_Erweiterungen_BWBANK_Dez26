package hkw;

import hkw.ofen.Ofencontroller;
public class JMain_03 {


	public static void main(String[] args) {
		System.out.println("enter main");
		Ofencontroller controller = new Ofencontroller();
		controller.verbrenneInteraktivAusHashMap();
		// controller.verbrenneSortiert();
		System.out.println("exit main");
	}

}
