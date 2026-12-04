package hkw.global;

public interface Brennbar extends Comparable<Brennbar> {
	int brennen();
	default int compareTo(Brennbar other) {
		return brennen() - other.brennen();
	}
}
