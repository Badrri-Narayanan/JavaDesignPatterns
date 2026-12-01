package designpatterns.behavioural.state;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import org.junit.jupiter.api.Test;

class ParcelTest {

    @Test
    void movesForwardFromOrderedToShippedToDelivered() {
        Parcel parcel = new Parcel();
        assertInstanceOf(OrderedState.class, parcel.getState());

        parcel.nextState();
        assertInstanceOf(ShippedState.class, parcel.getState());

        parcel.nextState();
        assertInstanceOf(DeliveredState.class, parcel.getState());

        parcel.nextState();
        assertInstanceOf(DeliveredState.class, parcel.getState());
    }

    @Test
    void movesBackwardsAndStopsAtOrdered() {
        Parcel parcel = new Parcel();
        parcel.nextState();
        parcel.nextState();

        parcel.previousState();
        assertInstanceOf(ShippedState.class, parcel.getState());

        parcel.previousState();
        parcel.previousState();
        assertInstanceOf(OrderedState.class, parcel.getState());
    }
}
