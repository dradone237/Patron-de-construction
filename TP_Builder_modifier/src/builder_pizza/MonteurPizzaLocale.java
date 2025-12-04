package builder_pizza;

public class MonteurPizzaLocale extends MonteurPizza {
    @Override
    public void monterPate() {
        System.out.println("Préparation de la pâte locale...");
        pizza.setPate("Manioc");
    }

    @Override
    public void monterSauce() {
        System.out.println("Ajout de la sauce...");
        pizza.setPate("Sauce Jaune");
    }

    @Override
    public void monterGarniture() {
        System.out.println("Ajout de la garniture...");
        pizza.setGarniture("Viande Hachée + Piment");
    }
}