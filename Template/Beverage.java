package m7.lab.Template;

public abstract class Beverage {
    protected final String name;
    private Boolean forcedCondiments = null;
    protected final IngredientInventory inventory = IngredientInventory.getInstance();

    protected Beverage(String name) {
        this.name = name;
    }

    public final void prepareRecipe() {
        try {
            boilWater();
            brew();
            pourInCup();
            if (customerWantsCondiments()) {
                addCondiments();
            } else {
                System.out.println(name + ": skipping condiments");
            }
            System.out.println(name + ": ready");
        } catch (IngredientNotAvailableException e) {
            System.out.println(name + ": cannot prepare drink - " + e.getMessage());
        } catch (Exception e) {
            System.out.println(name + ": unexpected error - " + e.getMessage());
        } finally {
            forcedCondiments = null;
        }
    }

    public final void prepareRecipe(boolean wantsCondiments) {
        this.forcedCondiments = wantsCondiments;
        prepareRecipe();
    }

    private void boilWater() {
        System.out.println(name + ": boiling water");
    }

    private void pourInCup() {
        System.out.println(name + ": pouring into cup");
    }

    protected abstract void brew() throws IngredientNotAvailableException;
    protected abstract void addCondiments() throws IngredientNotAvailableException;

    protected boolean customerWantsCondiments() {
        if (forcedCondiments != null) return forcedCondiments;
        return true;
    }

    public String getName() {
        return name;
    }
}