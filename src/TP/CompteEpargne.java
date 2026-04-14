package TP;

 class CompteEpargne extends Compte{
	private double tauxInteret;
	public CompteEpargne(String numero, String titulaire, double solde, double tauxInteret) {
		super(numero,titulaire,solde);	
		this.tauxInteret=tauxInteret;
	}
	public void calculerInternet() {
		solde+=solde*tauxInteret;
	}
	public void retirer(double montant) {
		if(solde<montant) {
			System.out.println("le solde insuffisant");
		}
	}
	

}
