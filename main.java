package tp1;

public class main {
	public static void main(String [] args) {
		personne p1=new personne();
		personne p2=new personne("Laribi","Med Yassine",19);
		System.out.println("\n ---------------------------\n");
		p1.affiche();
		System.out.println("\n ---------------------------\n");
		p2.affiche();
		System.out.println("\n ---------------------------\n");
		System.out.println(p1.sameLastName(p2));
		System.out.println("\n ---------------------------\n");
		if(p1.getAge()>p2.getAge()) {
			System.out.println(p1.getNom()+" is older than "+p2.getNom());
			
		}else {
			System.out.println(p2.getNom()+" is older than "+p1.getNom());
			
		}
		
		
		
		
		
	}

}
