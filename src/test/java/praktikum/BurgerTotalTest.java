package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@RunWith(Parameterized.class)
public class BurgerTotalTest {

    @Mock
    private Bun bunMock;
    @Mock
    private Ingredient ingredientMock;

    private Burger burger;

    @Parameterized.Parameter(0)
    public int howManyIngredients;
    @Parameterized.Parameter(1)
    public float expectedCost;

    @Parameterized.Parameters(name = "ингр={0}, цена={1}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {0, 200f},
                {1, 250f},
                {3, 350f}
        });
    }

    @Before
    public void setup() {
        MockitoAnnotations.openMocks(this);
        when(bunMock.getPrice()).thenReturn(100f);
        when(ingredientMock.getPrice()).thenReturn(50f);
        when(bunMock.getName()).thenReturn("Classic");
        burger = new Burger();
    }

    @Test
    public void computeTotalPriceCorrectForGivenIngredients() {
        burger.setBuns(bunMock);
        for (int i = 0; i < howManyIngredients; i++) {
            burger.addIngredient(ingredientMock);
        }
        assertEquals(expectedCost, burger.getPrice(), 0.01f);
    }

    @Test(expected = NullPointerException.class)
    public void priceWithoutBunThrowsException() {
        burger.getPrice();
    }
}