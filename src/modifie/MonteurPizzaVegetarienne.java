package modifie;

public class MonteurPizzaVegetarienne extends MonteurPizza {
    @Override
    public void monterPate() {
        pizza.setPate("fine");
    }

    @Override
    public void monterSauce() {
        pizza.setSauce("tomate basilic");
    }

    @Override
    public void monterGarniture() {
        pizza.setGarniture("poivrons+olives+champignons");
    }
}