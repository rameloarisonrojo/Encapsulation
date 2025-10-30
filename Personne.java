public class Personne {
   private String nom;
   private int age;

   public void setNom(String nom) {
    this.nom = nom;
   }

   public String getNom() {
    return nom;
   }

   public void setAge(int age) {
    if(age >= 0) {
        this.age = age;
    }
   }

   public int getAge() {
    return age;
   }
}
