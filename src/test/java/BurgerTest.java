import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import praktikum.Bun;
import praktikum.Burger;
import praktikum.Ingredient;
import praktikum.IngredientType;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {

    private Burger burger;

    @Mock
    private Bun mockBun;

    @Mock
    private Ingredient mockIngredient1;

    @Mock
    private Ingredient mockIngredient2;

    @Mock
    private Ingredient mockIngredient3;

    @Before
    public void setUp() {
        burger = new Burger();

        // Настройка моков для булочки
        when(mockBun.getName()).thenReturn("test bun");
        when(mockBun.getPrice()).thenReturn(100f);

        // Настройка моков для ингредиентов
        when(mockIngredient1.getType()).thenReturn(IngredientType.SAUCE);
        when(mockIngredient1.getName()).thenReturn("sauce 1");
        when(mockIngredient1.getPrice()).thenReturn(50f);

        when(mockIngredient2.getType()).thenReturn(IngredientType.FILLING);
        when(mockIngredient2.getName()).thenReturn("filling 1");
        when(mockIngredient2.getPrice()).thenReturn(75f);

    }

    @Test
    public void setBuns_ShouldSetBunCorrectly() {
        burger.setBuns(mockBun);
        assertEquals("Булочка должна быть установлена корректно", mockBun, burger.bun);
    }

    @Test
    public void addIngredient_ShouldAddIngredientToList() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);

        assertEquals("В списке должен быть 1 ингредиент", 1, burger.ingredients.size());
        assertTrue("Список должен содержать добавленный ингредиент",
                burger.ingredients.contains(mockIngredient1));
    }

    @Test
    public void addMultipleIngredients_ShouldAddAllIngredients() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
        burger.addIngredient(mockIngredient3);

        assertEquals("В списке должно быть 3 ингредиента", 3, burger.ingredients.size());
    }

    @Test
    public void removeIngredient_ShouldRemoveIngredientByIndex() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
        burger.addIngredient(mockIngredient3);

        burger.removeIngredient(1);

        assertEquals("После удаления должно остаться 2 ингредиента", 2, burger.ingredients.size());
        assertTrue("Первый ингредиент должен остаться", burger.ingredients.contains(mockIngredient1));
        assertTrue("Третий ингредиент должен остаться", burger.ingredients.contains(mockIngredient3));
        assertFalse("Второй ингредиент должен быть удален", burger.ingredients.contains(mockIngredient2));
    }

    @Test
    public void moveIngredient_ShouldMoveIngredientToNewPosition() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);
        burger.addIngredient(mockIngredient3);

        // Перемещаем элемент с индексом 2 на позицию 0
        burger.moveIngredient(2, 0);

        assertEquals("Ингредиент 3 должен быть на позиции 0", mockIngredient3, burger.ingredients.get(0));
        assertEquals("Ингредиент 1 должен быть на позиции 1", mockIngredient1, burger.ingredients.get(1));
        assertEquals("Ингредиент 2 должен быть на позиции 2", mockIngredient2, burger.ingredients.get(2));
    }

    @Test
    public void getPrice_ShouldCalculateCorrectTotalPrice() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);

        float expectedPrice = mockBun.getPrice() * 2 + mockIngredient1.getPrice() + mockIngredient2.getPrice();

        assertEquals("Общая цена должна быть рассчитана корректно",
                expectedPrice, burger.getPrice(), 0.001);
    }

    @Test
    public void getPrice_WithoutIngredients_ShouldReturnOnlyBunPrice() {
        burger.setBuns(mockBun);

        float expectedPrice = mockBun.getPrice() * 2;

        assertEquals("Цена без ингредиентов должна быть только стоимость булочек",
                expectedPrice, burger.getPrice(), 0.001);
    }

    @Test
    public void getReceipt_ShouldGenerateCorrectReceipt() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient1);
        burger.addIngredient(mockIngredient2);

        String receipt = burger.getReceipt();

        assertTrue("Чек должен содержать имя булочки",
                receipt.contains("(==== test bun ====)"));
        assertTrue("Чек должен содержать информацию о соусе",
                receipt.contains("= sauce sauce 1 ="));
        assertTrue("Чек должен содержать информацию о начинке",
                receipt.contains("= filling filling 1 ="));
        assertTrue("Чек должен содержать общую цену",
                receipt.contains(String.format("Price: %.6f", burger.getPrice())));
    }

}