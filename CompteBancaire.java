public class CompteBancaire {
    private String numeroCompte;
    private double solde;

    public CompteBancaire(String numeroCompte, double solde) {
        this.numeroCompte = numeroCompte;
        this.solde = solde;
    }

    public CompteBancaire(String numeroCompte) {
        this(numeroCompte, 0);
    }

    public void deposer(double montant) {
        if(montant > 0) solde += montant;
        else System.out.println("Montant invalide !");
    }

    public void retirer(double montant) {
        if(montant <= solde) solde -= montant;
        else System.out.println("Fonds insuffisants !");
    }

    public void afficherInfos() {
        System.out.println("Compte n° " + numeroCompte + " | Solde : " + solde + " £");
    }


    public String getNumeroCompte() {
        return numeroCompte;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }
}
