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

// серый комментарий: параметризованный тест — проверяет расчёт цены для разного количества ингредиентов
@RunWith(Parameterized.class)
public class BurgerTotalTest {

    @Mock
    private Bun bunMock;               // серый комментарий: мок булочки
    @Mock
    private Ingredient ingredientMock; // серый комментарий: мок одного ингредиента

    private Burger burger;

    @Parameterized.Parameter(0)
    public int howManyIngredients;     // серый комментарий: количество добавляемых ингредиентов (0,1,3)
    @Parameterized.Parameter(1)
    public float expectedCost;         // серый комментарий: ожидаемая цена бургера

    // серый комментарий: данные для параметризации — пары (количество ингредиентов, ожидаемая цена)
    @Parameterized.Parameters(name = "ингр={0}, цена={1}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {0, 200f},   // серый комментарий: только булка (100*2)
                {1, 250f},   // серый комментарий: булка + 1 ингредиент (50)
                {3, 350f}    // серый комментарий: булка + 3 ингредиента (3*50)
        });
    }

    @Before
    public void setup() {
        // серый комментарий: инициализация моков и настройка заглушек
        MockitoAnnotations.openMocks(this);
        when(bunMock.getPrice()).thenReturn(100f);
        when(ingredientMock.getPrice()).thenReturn(50f);
        when(bunMock.getName()).thenReturn("Classic");
        burger = new Burger();
    }

    // серый комментарий: тест проверяет корректность вычисления цены
    @Test
    public void computeTotalPrice_correctForGivenIngredients() {
        burger.setBuns(bunMock);
        for (int i = 0; i < howManyIngredients; i++) {
            burger.addIngredient(ingredientMock);
        }
        assertEquals(expectedCost, burger.getPrice(), 0.01f);
    }

    // серый комментарий: проверка выброса исключения, если булочка не установлена
    @Test(expected = NullPointerException.class)
    public void priceWithoutBun_throwsException() {
        burger.getPrice();
    }
}