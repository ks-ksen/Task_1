import org.junit.Test;
import praktikum.IngredientType;

import java.util.Arrays;

import static org.junit.Assert.*;

public class IngredientTypeTest {

    @Test
    public void ingredientType_ShouldHaveCorrectEnumValues() {
        IngredientType[] types = IngredientType.values();

        assertEquals("Должно быть ровно 2 типа ингредиентов", 2, types.length);
        assertTrue("Должен присутствовать тип SAUCE",
                Arrays.asList(types).contains(IngredientType.SAUCE));
        assertTrue("Должен присутствовать тип FILLING",
                Arrays.asList(types).contains(IngredientType.FILLING));
    }
}