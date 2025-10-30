import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Banque banque = new Banque();

        while (true) {
            System.out.println(" ----------------- ");
            System.out.println(" | MENU BANCAIRE | ");
            System.out.println(" ----------------- ");
            System.out.println("1. Créer un compte");
            System.out.println("2. Afficher tous les comptes");
            System.out.println("3. Rechercher un compte");
            System.out.println("4. Dépôt");
            System.out.println("5. Retrait");
            System.out.println("6. Quitter");
            System.out.print("Veuillez entrer votre choix : ");
            int choix = sc.nextInt();
            sc.nextLine(); // consomme le retour à la ligne

            switch (choix) {
                case 1:
                    System.out.print("Entrer le numéro de compte : ");
                    String numero = sc.nextLine();
                    if (!banque.existeDeja(numero)) {
                        System.out.print("Entrer le solde de votre compte : ");
                        int solde = sc.nextInt();
                        CompteBancaire nouveau = new CompteBancaire(numero, solde);
                        banque.ajouterCompte(nouveau);                
                        System.out.println("✅ Compte ajouté avec succès !");
                    } else {
                        System.out.println("⚠️ Le compte " + numero + " existe déjà ! Veuillez réessayer à nouveau ! ");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Liste des comptes ---");
                    banque.afficherComptes();
                    break;

                case 3:
                    System.out.print("Entrer le numéro du compte à rechercher : ");
                    String numRecherche = sc.nextLine();
                    CompteBancaire compteRecherche = banque.rechercherCompte(numRecherche);

                    if (compteRecherche != null) {
                        compteRecherche.afficherInfos();
                    } else {
                        System.out.println("❌ Compte non trouvé !");
                    }
                    break;

                case 4:
                    System.out.print("Entrer le numéro du compte pour le dépôt : ");
                    String numDepot = sc.nextLine();
                    CompteBancaire compteDepot = banque.rechercherCompte(numDepot);

                    if (compteDepot != null) {
                        System.out.print("Entrer le montant à déposer : ");
                        double montant = sc.nextDouble();
                        compteDepot.deposer(montant);
                        System.out.println("✅ Dépôt effectué !");
                    } else {
                        System.out.println("❌ Compte non trouvé !");
                    }
                    break;

                case 5:
                    System.out.print("Entrer le numéro du compte pour le retrait : ");
                    String numRetrait = sc.nextLine();
                    CompteBancaire compteRetrait = banque.rechercherCompte(numRetrait);

                    if (compteRetrait != null) {
                        System.out.print("Entrer le montant à retirer : ");
                        double montant = sc.nextDouble();
                        compteRetrait.retirer(montant);
                    } else {
                        System.out.println("❌ Compte non trouvé !");
                    }
                    break;

                case 6:
                    System.out.println("👋 Merci d'avoir utilisé notre système !");
                    sc.close();
                    return;

                default:
                    System.out.println("⚠️ Choix invalide !");
            }
        }
    }
}
