import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProductMain {
    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
                new Product("Laptop", "Electronics", 1200.0, 5),
                new Product("Mouse", "Electronics", 25.0, 0),
                new Product("Book - Java", "Books", 40.0, 10),
                new Product("Keyboard", "Electronics", 45.0, 0),
                new Product("Notebook", "Stationery", 5.0, 20)
        );

        products.stream()
                .filter(p->p.stock==0)
                .map(p->p.name)
                .forEach(System.out::println);

        double totalValue = products.stream()
                .filter(p -> p.category.equals("Books"))
                .mapToDouble(p -> p.price * p.stock)
                .sum();

        System.out.println("Books kateqoriyasının ümumi dəyəri: " + totalValue);


        Map<String, List<Product>> productsByCategory = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));



        productsByCategory.forEach((category, list) -> {
            System.out.println(category + ":");
            list.forEach(p -> System.out.println("  " + p.name));
        });

        Map<String, Double> averagePriceByCategory = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.category,
                        Collectors.averagingDouble(p -> p.price)
                ));


        averagePriceByCategory.forEach((category, avgPrice) ->
                System.out.println(category + ": " + avgPrice));

    }

}
