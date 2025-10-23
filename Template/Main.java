package m7.lab.Template;

public class Main {
    public static void main(String[] args) {
        IngredientInventory inv = IngredientInventory.getInstance();
        inv.addIngredient("tea_leaves", 2);
        inv.addIngredient("lemon", 1);
        inv.addIngredient("coffee_beans", 2);
        inv.addIngredient("sugar", 3);
        inv.addIngredient("milk_regular", 1);
        inv.addIngredient("milk_almond", 0);
        inv.addIngredient("milk", 1);
        inv.addIngredient("cocoa_powder", 1);
        inv.addIngredient("whipped_cream", 1);

        Beverage tea = new Tea("Green Tea");
        Beverage coffee = new Coffee("Espresso", "almond");
        Beverage coffeeDefaultMilk = new Coffee("Latte", "regular");
        Beverage hotChocolate = new HotChocolate("Hot Chocolate");

        System.out.println("Preparing tea:");
        tea.prepareRecipe();

        System.out.println();

        System.out.println("Preparing coffee (custom milk, will fallback or fail):");
        coffee.prepareRecipe();

        System.out.println();

        System.out.println("Preparing coffee (forced no condiments):");
        coffeeDefaultMilk.prepareRecipe(false);

        System.out.println();

        System.out.println("Preparing hot chocolate:");
        hotChocolate.prepareRecipe();

        System.out.println();

        System.out.println("Attempting to prepare tea again (may fail if ingredients missing):");
        tea.prepareRecipe();
    }
}