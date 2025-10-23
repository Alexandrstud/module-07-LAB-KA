package m7.lab.Template;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class IngredientInventory {
    private static final IngredientInventory INSTANCE = new IngredientInventory();
    private final Map<String, Integer> stock = Collections.synchronizedMap(new HashMap<>());

    private IngredientInventory() {}

    public static IngredientInventory getInstance() {
        return INSTANCE;
    }

    public void addIngredient(String name, int amount) {
        if (name == null || amount <= 0) return;
        synchronized (stock) {
            stock.put(name, stock.getOrDefault(name, 0) + amount);
        }
    }

    public void useIngredient(String name, int amount) throws IngredientNotAvailableException {
        if (name == null || amount <= 0) return;
        synchronized (stock) {
            int available = stock.getOrDefault(name, 0);
            if (available < amount) {
                throw new IngredientNotAvailableException("Ingredient '" + name + "' required: " + amount + ", available: " + available);
            }
            stock.put(name, available - amount);
        }
    }

    public int getQuantity(String name) {
        synchronized (stock) {
            return stock.getOrDefault(name, 0);
        }
    }
}