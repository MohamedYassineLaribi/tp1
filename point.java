package tp1;

public class point {
	private String NOM;
	private int Abscisse;
	private int Ordonnee;
	public String getNom() {
		return NOM;
	}
	public void setNom(String nOM) {
		NOM = nOM;
	}
	public int getAbscisse() {
		return Abscisse;
	}
	public void setAbscisse(int abscisse) {
		Abscisse = abscisse;
	}
	public int getOrdonnee() {
		return Ordonnee;
	}
	public void setOrdonnee(int ordonnee) {
		Ordonnee = ordonnee;
	}
	void Affiche () {
		System.out.println(getNom()+"("+getAbscisse()+","+getOrdonnee()+")");
	}
	void TranslHoriz (int a) {
		this.Abscisse+=a;
	}
	void TranslVert (int a) {
		this.Ordonnee+=a;
	}
	void Translation (int a, int b) {
		this.Abscisse+=a;
		this.Ordonnee+=a;
		
	}
	boolean Coincide (point p) {
		return this.Abscisse==p.Abscisse && this.Ordonnee==p.Ordonnee;
	
	
}
	public point(int a,int b) {
		this.Abscisse=a;
		this.Ordonnee=b;
	}
	public point(String a,int b,int c) {
		this.NOM=a;
		this.Abscisse=b;
		this.Ordonnee=c;
	}
	public point(String a) {
		this.NOM=a;
	}
}
