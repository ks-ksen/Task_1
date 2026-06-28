import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import praktikum.Bun;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class BunTest {

    private final String name;
    private final float price;

    public BunTest(String name, float price) {
        this.name = name;
        this.price = price;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                {"black bun", 100f},
                {"white bun", 200f},
                {"red bun", 300f},
                {"", 0f},
                {"super bun", 999.99f}
        });
    }

    @Test
    public void getName_ShouldReturnCorrectName() {
        Bun bun = new Bun(name, price);
        assertEquals("Метод getName должен возвращать имя булочки", name, bun.getName());
    }

    @Test
    public void getPrice_ShouldReturnCorrectPrice() {
        Bun bun = new Bun(name, price);
        assertEquals("Метод getPrice должен возвращать цену булочки", price, bun.getPrice(), 0.001);
    }
}