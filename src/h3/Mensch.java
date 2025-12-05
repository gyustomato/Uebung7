package h3;

public class Mensch {
	public String name = "Dilan";
	public int gebJahr = 2007;
	public int alter = 18;
	
	public void setName(String newName) {
		name = newName;
	}
	
	public void setGebJahr(int newGebJahr) {
		if(newGebJahr/1000 != 0 && newGebJahr > 0)
		gebJahr = newGebJahr;
		else {
			System.out.println("Das Geburtsjahr muss eine vierstellige positive Zahl sein!");
		}
	}
	
	public void setAlter() {
		alter = 2025 - gebJahr;
	}
	
	public String getName() {
		return name;
	}
	
	public int getGebJahr() {
		return gebJahr;
	}
	
	public int getAlter() {
		return alter;
	}
}
