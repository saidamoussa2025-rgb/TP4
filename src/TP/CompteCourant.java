package TP;

 class CompteCourant extends Compte {
	 private double decouvertAutorise;

	 public CompteCourant(String numero, String titulaire, double solde, double decouvertAutorise) {
		 super(numero,titulaire,solde);
		 this.decouvertAutorise=decouvertAutorise;
	 }
	 public void retirer(double montant) {
		 if(solde-montant>=-decouvertAutorise) {
			 solde -= montant;
			 System.out.println("Retrait Autorisé");
		 }else {
			 System.out.println("Retrait Refusé");
		 }
	 }
	 public void afficher() {
		 super.afficher();
		 System.out.println("Le decouvert Autorisé :"+decouvertAutorise);
	 }
}
