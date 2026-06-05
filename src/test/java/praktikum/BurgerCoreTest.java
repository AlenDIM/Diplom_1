package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;

public class BurgerCoreTest {

    @Mock
    private Bun bunMock;
    @Mock
    private Ingredient meat;
    @Mock
    private Ingredient cheese;
    @Mock
    private Ingredient sauce;

    private Burger burger;

    @Before
    public void init() {
        MockitoAnnotations.openMocks(this);
        when(bunMock.getName()).thenReturn("Sesame");
        when(bunMock.getPrice()).thenReturn(100f);
        when(meat.getName()).thenReturn("Patty");
        when(meat.getType()).thenReturn(IngredientType.FILLING);
        when(meat.getPrice()).thenReturn(50f);
        when(cheese.getName()).thenReturn("Cheddar");
        when(cheese.getType()).thenReturn(IngredientType.FILLING);
        when(cheese.getPrice()).thenReturn(50f);
        when(sauce.getName()).thenReturn("Ketchup");
        when(sauce.getType()).thenReturn(IngredientType.SAUCE);
        when(sauce.getPrice()).thenReturn(50f);
        burger = new Burger();
    }

    @Test
    public void bunAssignmentSavesReference() {
        burger.setBuns(bunMock);
        assertSame(bunMock, burger.bun);
    }

    @Test
    public void addingIngredientIncreasesListSize() {
        burger.addIngredient(meat);
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void removalByIndexDecreasesListSize() {
        burger.addIngredient(meat);
        burger.addIngredient(cheese);
        burger.removeIngredient(0);
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void removalByIndexKeepsCorrectRemainingElement() {
        burger.addIngredient(meat);
        burger.addIngredient(cheese);
        burger.removeIngredient(0);
        assertEquals(cheese, burger.ingredients.get(0));
    }

    @Test
    public void movingIngredientChangesFirstPosition() {
        burger.addIngredient(meat);
        burger.addIngredient(cheese);
        burger.addIngredient(sauce);
        burger.moveIngredient(0, 2);
        assertEquals(cheese, burger.ingredients.get(0));
    }

    @Test
    public void movingIngredientChangesSecondPosition() {
        burger.addIngredient(meat);
        burger.addIngredient(cheese);
        burger.addIngredient(sauce);
        burger.moveIngredient(0, 2);
        assertEquals(sauce, burger.ingredients.get(1));
    }

    @Test
    public void movingIngredientChangesThirdPosition() {
        burger.addIngredient(meat);
        burger.addIngredient(cheese);
        burger.addIngredient(sauce);
        burger.moveIngredient(0, 2);
        assertEquals(meat, burger.ingredients.get(2));
    }

    @Test
    public void priceWithOnlyBunIsDoubleBunPrice() {
        burger.setBuns(bunMock);
        assertEquals(200f, burger.getPrice(), 0.01f);
    }

    @Test
    public void receiptContainsBreadName() {
        burger.setBuns(bunMock);
        burger.addIngredient(meat);
        assertTrue(burger.getReceipt().contains("Sesame"));
    }

    @Test
    public void receiptContainsKetchup() {
        burger.setBuns(bunMock);
        burger.addIngredient(sauce);
        burger.addIngredient(meat);
        assertTrue(burger.getReceipt().contains("Ketchup"));
    }

    @Test
    public void receiptContainsPatty() {
        burger.setBuns(bunMock);
        burger.addIngredient(sauce);
        burger.addIngredient(meat);
        assertTrue(burger.getReceipt().contains("Patty"));
    }

    @Test
    public void receiptContainsPriceLabel() {
        burger.setBuns(bunMock);
        burger.addIngredient(meat);
        burger.addIngredient(cheese);
        assertTrue(burger.getReceipt().contains("Price:"));
    }

    @Test
    public void receiptContainsTotalPriceNumber() {
        burger.setBuns(bunMock);
        burger.addIngredient(meat);
        burger.addIngredient(cheese);
        assertTrue(burger.getReceipt().contains("300"));
    }

    @Test(expected = NullPointerException.class)
    public void receiptWithoutBunFails() {
        burger.getReceipt();
    }
}