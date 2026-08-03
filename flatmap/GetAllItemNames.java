package collection.flatmap;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class GetAllItemNames {

    public static void main(String[] args) {

        List<Order> orders = Arrays.asList(

                new Order(101, Arrays.asList(
                        new Item("Laptop"),
                        new Item("Mouse")
                )),

                new Order(102, Arrays.asList(
                        new Item("Keyboard"),
                        new Item("Monitor")
                )),

                new Order(103, Arrays.asList(
                        new Item("Headphone"),
                        new Item("Webcam")
                ))
        );

        List<String> itemNames = orders.stream()
                .flatMap(order -> order.getItems().stream())
                .map(Item::getName)
                .collect(Collectors.toList());

        System.out.println("Item Names: " + itemNames);
    }
}