import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import praktikum.Ingredient;
import praktikum.IngredientType;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class IngredientTest {

    private final IngredientType type;
    private final String name;
    private final float price;

    public IngredientTest(IngredientType type, String name, float price) {
        this.type = type;
        this.name = name;
        this.price = price;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                {IngredientType.SAUCE, "hot sauce", 100f},
                {IngredientType.SAUCE, "sour cream", 200f},
                {IngredientType.FILLING, "cutlet", 100f},
                {IngredientType.FILLING, "dinosaur", 200f},
                {IngredientType.SAUCE, "", 0f}
        });
    }

    @Test
    public void getType_ShouldReturnCorrectType() {
        Ingredient ingredient = new Ingredient(type, name, price);
        assertEquals("Метод getType должен возвращать правильный тип", type, ingredient.getType());
    }

    @Test
    public void getName_ShouldReturnCorrectName() {
        Ingredient ingredient = new Ingredient(type, name, price);
        assertEquals("Метод getName должен возвращать правильное имя", name, ingredient.getName());
    }

    @Test
    public void getPrice_ShouldReturnCorrectPrice() {
        Ingredient ingredient = new Ingredient(type, name, price);
        assertEquals("Метод getPrice должен возвращать правильную цену", price, ingredient.getPrice(), 0.001);
    }
}