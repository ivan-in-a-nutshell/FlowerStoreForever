package com.example.demo.delivery;

import com.example.demo.item.Flower;
import com.example.demo.item.Item;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class DeliveryStrategyTest {
    @Test
    void testPostDelivery() {
        Delivery delivery = new PostDeliveryStrategy();
        List<Item> items = List.of(
                new Flower(1, 1, "Red", "Rose"),
                new Flower(2, 2, "White", "Lily")
        );
        String result = delivery.deliver(items);
        assertEquals("Delivering 2 items by Post.", result);
    }

    @Test
    void testDHLDelivery() {
        Delivery delivery = new DHLDeliveryStrategy();
        List<Item> items = List.of(
                new Flower(1, 1, "Red", "Rose")
        );
        String result = delivery.deliver(items);
        assertEquals("Delivering 1 items by DHL.", result);
    }
}
