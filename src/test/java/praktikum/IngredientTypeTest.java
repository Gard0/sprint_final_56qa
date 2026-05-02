package praktikum;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;

public class IngredientTypeTest {

    @Test
    public void ingredientTypeShouldContainExpectedValues() {
        IngredientType[] expectedTypes = {IngredientType.SAUCE, IngredientType.FILLING};

        assertArrayEquals(expectedTypes, IngredientType.values());
    }
}
