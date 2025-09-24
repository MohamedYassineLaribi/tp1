package tp1;

public class personne {
	private String nom;
	private String prenom;
	private int  age;
	private String sexe;
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getSexe() {
		return sexe;
	}
	public void setSexe(String sexe) {
		this.sexe = sexe;
	}
	public personne(){
		this.nom="Ben ALI";
		this.prenom="Med";
		this.age=30;
		
	}
	public personne(String nom,String prenom,int age) {
		this.nom=nom;
		this.prenom=prenom;
		this.age=age;
	}
	void affiche(){
		System.out.println(this.getPrenom()+" "+this.getNom()+" "+this.getAge());
}
	boolean sameLastName(personne p) {
		return this.nom.compareTo(p.nom)==0;
	}
}
