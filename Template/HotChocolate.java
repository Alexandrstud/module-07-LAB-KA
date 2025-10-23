package m7.lab.Template;

public class HotChocolate extends Beverage {
    public HotChocolate(String name) {
        super(name);
    }

    @Override
    protected void brew() throws IngredientNotAvailableException {
        inventory.useIngredient("cocoa_powder", 1);
        inventory.useIngredient("sugar", 1);
        System.out.println(name + ": mixing cocoa with hot water");
    }

    @Override
    protected void addCondiments() throws IngredientNotAvailableException {
        inventory.useIngredient("whipped_cream", 1);
        System.out.println(name + ": adding whipped cream");
    }

    @Override
    protected boolean customerWantsCondiments() {
        return true;
    }
}