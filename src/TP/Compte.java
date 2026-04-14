package TP;

public class Compte {
	protected String numero;
	protected String titulaire;
	protected double solde;
	public Compte(String numero, String titulaire, double solde){
		this.numero=numero;
		this.titulaire=titulaire;
		this.solde=solde;
	}
	//on ne peut pas utiliser les getters et setters car la classe contient seulement les variables protected
	
	public void deposer(double montant) {
			solde+=montant;
			System.out.println( "Montant de dépôt valide.");
		}
	public void retirer(double montant) {
		if(solde>=montant) {
			solde -= montant;
			System.out.println("le solde est suffisant.");
		}
	}
	public void afficher() {
		System.out.println("Numéro:"+" "  +numero);
		System.out.println("Titulaire"+" "  +titulaire);
		System.out.println("Solde:"+" "  +solde);
	}
	}

