package designpatterns.creational.builder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class PizzaTest {

    @Test
    void usesDefaultsForOptionalParts() {
        Pizza pizza = Pizza.builder(Pizza.Size.MEDIUM).build();

        assertEquals(Pizza.Crust.REGULAR, pizza.getCrust());
        assertEquals(List.of(), pizza.getToppings());
        assertFalse(pizza.hasExtraCheese());
    }

    @Test
    void buildsAPizzaStepByStep() {
        Pizza pizza = Pizza.builder(Pizza.Size.LARGE)
                .crust(Pizza.Crust.THIN)
                .topping("olives")
                .topping("corn")
                .extraCheese()
                .build();

        assertEquals(Pizza.Size.LARGE, pizza.getSize());
        assertEquals(Pizza.Crust.THIN, pizza.getCrust());
        assertEquals(List.of("olives", "corn"), pizza.getToppings());
        assertTrue(pizza.hasExtraCheese());
    }

    @Test
    void builtPizzaIsUnaffectedByLaterBuilderChanges() {
        Pizza.Builder builder = Pizza.builder(Pizza.Size.MEDIUM).topping("onion");
        Pizza first = builder.build();

        builder.topping("tomato");

        assertEquals(List.of("onion"), first.getToppings());
    }

    @Test
    void rejectsInvalidCombinations() {
        assertThrows(IllegalStateException.class,
                () -> Pizza.builder(Pizza.Size.SMALL).crust(Pizza.Crust.CHEESE_BURST).build());

        Pizza.Builder tooMany = Pizza.builder(Pizza.Size.LARGE);
        for (int i = 0; i < 6; i++) {
            tooMany.topping("topping " + i);
        }
        assertThrows(IllegalStateException.class, tooMany::build);
    }
}
