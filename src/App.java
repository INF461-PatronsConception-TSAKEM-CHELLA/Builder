public class App {
    public static void main(String[] args) {
        // ==========================================
        // 1. TEST DE L'EXEMPLE DU COURS (2 pizzas)
        // ==========================================
        System.out.println("=== EXEMPLE DU COURS (Builder) ===");
        cours.Directeur dirCours = new cours.Directeur();

        System.out.println("--- Pizza Reine Fabriquée ---");
        dirCours.construirePizzaReine().print();

        System.out.println("--- Pizza Piquante Fabriquée ---");
        dirCours.construirePizzaPiquante().print();

        // ==========================================
        // 2. TEST DE L'EXEMPLE MODIFIE (3 pizzas)
        // ==========================================
        System.out.println("\n=== EXEMPLE MODIFIE (Ajout Pizza Végétarienne) ===");
        modifie.Directeur dirModifie = new modifie.Directeur();

        System.out.println("--- Pizza Reine Fabriquée ---");
        dirModifie.construirePizzaReine().print();

        System.out.println("--- Pizza Piquante Fabriquée ---");
        dirModifie.construirePizzaPiquante().print();

        System.out.println("--- Pizza Végétarienne Fabriquée ---");
        dirModifie.construirePizzaVegetarienne().print();
    }
}