package m7.lab.Template;

public class Tea extends Beverage {
    public Tea(String name) {
        super(name);
    }

    @Override
    protected void brew() throws IngredientNotAvailableException {
        inventory.useIngredient("tea_leaves", 1);
        System.out.println(name + ": steeping the tea");
    }

    @Override
    protected void addCondiments() throws IngredientNotAvailableException {
        inventory.useIngredient("lemon", 1);
        System.out.println(name + ": adding lemon");
    }
}