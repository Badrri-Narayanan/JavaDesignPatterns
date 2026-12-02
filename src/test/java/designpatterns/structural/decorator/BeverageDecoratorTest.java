package designpatterns.structural.decorator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BeverageDecoratorTest {

    @Test
    void plainBeverageHasItsBasePrice() {
        assertEquals("Tea", new Tea().getDescription());
        assertEquals(20, new Tea().getCostInRupees());
    }

    @Test
    void decoratorsStackDescriptionAndCost() {
        Beverage masalaChai = new Cardamom(new Sugar(new Milk(new Tea())));

        assertEquals("Tea, milk, sugar, cardamom", masalaChai.getDescription());
        assertEquals(20 + 10 + 5 + 8, masalaChai.getCostInRupees());
    }

    @Test
    void theSameDecoratorCanBeAppliedMoreThanOnce() {
        Beverage doubleSugarCoffee = new Sugar(new Sugar(new Coffee()));

        assertEquals("Filter coffee, sugar, sugar", doubleSugarCoffee.getDescription());
        assertEquals(40, doubleSugarCoffee.getCostInRupees());
    }
}
