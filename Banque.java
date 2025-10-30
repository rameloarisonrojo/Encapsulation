import java.util.ArrayList;

public class Banque {
    private ArrayList<CompteBancaire> comptes = new ArrayList<>();

    // ✅ Vérifie si un compte existe déjà
    public boolean existeDeja(String numero) {
        for (CompteBancaire c : comptes) {
            if (c.getNumeroCompte().equals(numero)) {
                return true;
            }
        }
        return false;
    }

    // ➕ Ajouter un compte
    public boolean ajouterCompte(CompteBancaire compte) {
        if (existeDeja(compte.getNumeroCompte())) {
            return false;
        } else {
            comptes.add(compte);
            return true;
        }
    }

    // 🔍 Rechercher un compte par numéro
    public CompteBancaire rechercherCompte(String numero) {
        for (CompteBancaire c : comptes) {
            if (c.getNumeroCompte().equals(numero)) {
                return c;
            }
        }
        return null;
    }

    // 📋 Afficher tous les comptes
    public void afficherComptes() {
        if (comptes.isEmpty()) {
            System.out.println("Aucun compte pour le moment.");
        } else {
            for (CompteBancaire c : comptes) {
                c.afficherInfos();
            }
        }
    }
}
