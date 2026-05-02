package praktikum;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class BurgerTest {

    private Burger burger;
    private Bun bun;
    private Ingredient sauce;
    private Ingredient filling;

    @Before
    public void setUp() {
        burger = new Burger();

        bun = mock(Bun.class);
        when(bun.getName()).thenReturn("black bun");
        when(bun.getPrice()).thenReturn(125.5f);

        sauce = mock(Ingredient.class);
        when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        when(sauce.getName()).thenReturn("hot sauce");
        when(sauce.getPrice()).thenReturn(15.0f);

        filling = mock(Ingredient.class);
        when(filling.getType()).thenReturn(IngredientType.FILLING);
        when(filling.getName()).thenReturn("cutlet");
        when(filling.getPrice()).thenReturn(80.0f);
    }

    @Test
    public void setBunsShouldStoreBun() {
        burger.setBuns(bun);

        assertSame(bun, burger.bun);
    }

    @Test
    public void addIngredientShouldAddIngredientToList() {
        burger.addIngredient(sauce);

        assertEquals(1, burger.ingredients.size());
        assertSame(sauce, burger.ingredients.get(0));
    }

    @Test
    public void removeIngredientShouldRemoveIngredientFromList() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
        assertSame(filling, burger.ingredients.get(0));
    }

    @Test
    public void moveIngredientShouldMoveIngredientToNewPosition() {
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        burger.moveIngredient(0, 1);

        assertSame(filling, burger.ingredients.get(0));
        assertSame(sauce, burger.ingredients.get(1));
    }

    @Test
    public void getPriceShouldReturnPriceOfBunsAndIngredients() {
        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        float actualPrice = burger.getPrice();

        assertEquals(346.0f, actualPrice, 0.0f);
    }

    @Test
    public void getReceiptShouldReturnFormattedReceipt() {
        burger.setBuns(bun);
        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        String actualReceipt = burger.getReceipt().replace("\r\n", "\n");

        String expectedReceipt =
                String.format("(==== %s ====)%n", "black bun") +
                        String.format("= %s %s =%n", "sauce", "hot sauce") +
                        String.format("= %s %s =%n", "filling", "cutlet") +
                        String.format("(==== %s ====)%n", "black bun") +
                        String.format("%nPrice: %f%n", burger.getPrice());
        expectedReceipt = expectedReceipt.replace("\r\n", "\n");

        assertEquals(expectedReceipt, actualReceipt);
    }
}
