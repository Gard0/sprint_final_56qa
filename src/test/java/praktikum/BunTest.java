package praktikum;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BunTest {

    @Test
    public void constructorShouldSetName() {
        Bun bun = new Bun("black bun", 100.5f);

        assertEquals("black bun", bun.getName());
    }

    @Test
    public void constructorShouldSetPrice() {
        Bun bun = new Bun("black bun", 100.5f);

        assertEquals(100.5f, bun.getPrice(), 0.0f);
    }
}
