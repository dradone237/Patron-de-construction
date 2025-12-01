//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Client {
    public static void main(String[] args) {
        System.out.println("Bonjour Dradone");

        // 1. Instanciation de la fabrique
        FabriqueProduit fabrique = new FabriqueProduit();
        Produit produit = null;

        // 2. Demande d'un Produit A
        System.out.println("--- Création A ---");
        produit = fabrique.createProduit(FabriqueProduit.TYPE_A);
        produit.methodeproduit();

        // 3. Demande d'un Produit B
        System.out.println("--- Création B ---");
        produit = fabrique.createProduit(FabriqueProduit.TYPE_B);
        produit.methodeproduit();

        // 4. Demande d'un Produit C
        System.out.println("--- Création C ---");
        produit = fabrique.createProduit(FabriqueProduit.TYPE_C);
        produit.methodeproduit();

        // 5. Test d'erreur
        try {
            System.out.println("--- Création Inconnue ---");
            fabrique.createProduit("D");
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur attrapée : " + e.getMessage());
        }
    }
}