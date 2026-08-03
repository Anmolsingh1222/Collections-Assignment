package collection.advancemapping1;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProductNamePriceMap {

    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
                new Product("Laptop", 75000),
                new Product("Mobile", 30000),
                new Product("Mouse", 700),
                new Product("Keyboard", 1500)
        );

        Map<String, Double> productPriceMap = products.stream()
                .collect(Collectors.toMap(
                        Product::getName,
                        Product::getPrice
                ));

        System.out.println(productPriceMap);
    }
}