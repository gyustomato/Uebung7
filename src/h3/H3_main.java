package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mensch a = new Mensch();
		System.out.println(a.getName());
		System.out.println(a.getGebJahr());
		System.out.println(a.getAlter());
		a.setName("Dalya");
		a.setGebJahr(2021);
		a.setAlter();
		System.out.println(a.getName());
		System.out.println(a.getGebJahr());
		System.out.println(a.getAlter());
	}

}
