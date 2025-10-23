package m7.lab.Template;

public class Coffee extends Beverage {
    private final String milkType;
    public Coffee(String name) {
        this(name, "regular");
    }
    public Coffee(String name, String milkType) {
        super(name);
        this.milkType = milkType == null ? "regular" : milkType;
    }

    @Override
    protected void brew() throws IngredientNotAvailableException {
        inventory.useIngredient("coffee_beans", 1);
        System.out.println(name + ": brewing the coffee");
    }

    @Override
    protected void addCondiments() throws IngredientNotAvailableException {
        inventory.useIngredient("sugar", 1);
        String milkKey = "milk_" + milkType.toLowerCase();
        if (inventory.getQuantity(milkKey) > 0) {
            inventory.useIngredient(milkKey, 1);
            System.out.println(name + ": adding " + milkType + " milk and sugar");
        } else if (inventory.getQuantity("milk") > 0) {
            inventory.useIngredient("milk", 1);
            System.out.println(name + ": preferred milk not available, adding generic milk and sugar");
        } else {
            throw new IngredientNotAvailableException("milk and alternatives missing");
        }
    }
}