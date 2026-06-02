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
    public void bunAssignment_savesReference() {
        burger.setBuns(bunMock);
        assertSame(bunMock, burger.bun);
    }

    @Test
    public void addingIngredient_increasesListSize() {
        burger.addIngredient(meat);
        assertEquals(1, burger.ingredients.size());
    }

    @Test
    public void removalByIndex_removesCorrectElement() {
        burger.addIngredient(meat);
        burger.addIngredient(cheese);
        burger.removeIngredient(0);
        assertEquals(1, burger.ingredients.size());
        assertEquals(cheese, burger.ingredients.get(0));
    }

    @Test
    public void movingIngredient_reordersList() {
        burger.addIngredient(meat);    // индекс 0
        burger.addIngredient(cheese);  // индекс 1
        burger.addIngredient(sauce);   // индекс 2
        burger.moveIngredient(0, 2);   // перемещаем meat с 0 на 2
        assertEquals(cheese, burger.ingredients.get(0));
        assertEquals(sauce, burger.ingredients.get(1));
        assertEquals(meat, burger.ingredients.get(2));
    }

    @Test
    public void priceWithOnlyBun_isDoubleBunPrice() {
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
    public void receiptShowsAllAddedIngredients() {
        burger.setBuns(bunMock);
        burger.addIngredient(sauce);
        burger.addIngredient(meat);
        String receipt = burger.getReceipt();
        assertTrue(receipt.contains("Ketchup"));
        assertTrue(receipt.contains("Patty"));
    }

    @Test
    public void receiptShowsFinalPrice() {
        burger.setBuns(bunMock);
        burger.addIngredient(meat);
        burger.addIngredient(cheese);
        String receipt = burger.getReceipt();
        assertTrue(receipt.contains("Price:"));
        assertTrue(receipt.contains("300"));
    }
    @Test(expected = NullPointerException.class)
    public void receiptWithoutBun_fails() {
        burger.getReceipt();
    }
}