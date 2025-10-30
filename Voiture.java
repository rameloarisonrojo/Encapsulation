public class Voiture {
    private String marque;
    private String modele;
    private int vitesse;

    public Voiture(String marque, String modele) {
        this.marque = marque;
        this.modele = modele;
        this.vitesse = 0;
    }

    public void afficherInfo() {
        System.out.println(marque + " " + modele + " (" + vitesse + " km/h)");
    }
}
