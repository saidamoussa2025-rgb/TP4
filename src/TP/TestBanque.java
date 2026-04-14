package TP;

public class TestBanque {

	public static void main(String[] args) {
		Compte[]cp=new Compte[4];
		cp[0]=new CompteCourant("C1","saida",1000,500);
		cp[1]=new CompteEpargne("E1","younes",2000,0.05);
		cp[1]=new ComptePremium("P1","meryem",3000,1000);
		cp[1]=new CompteCourant("C2","ahmed",2500,300);
		
		for (Compte c:cp) {
			c.deposer(200);
			c.retirer(300);
			c.afficher();
		}
		
		for(Compte c:cp) {
			if(c instanceof CompteEpargne) {
				c.afficher();
			}
		}
		Compte c = new CompteEpargne("E2", "Test", 1000, 0.05);
		CompteCourant cc = (CompteCourant) c;

	}

}
