import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Integer>numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        IntSummaryStatistics collect = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.summarizingInt(n -> n));


        System.out.println("Cüt ədədlərin sayı: " + collect.getCount());
        System.out.println("Cəmi: " + collect.getSum());
        System.out.println("Orta qiymət: " + collect.getAverage());
        System.out.println("Min: " + collect.getMin());
        System.out.println("Max: " + collect.getMax());




        List<String> words = Arrays.asList("apple", "cat", "banana", "dog", "kiwi");

        Map<Integer,List<String>> byLength = words.stream()
                .collect(Collectors.groupingBy(String::length));

        System.out.println(byLength);

        List<String> transformed = words.stream()
                .map(word ->word.substring(0,1).toUpperCase()+word.substring(1).toLowerCase())
                .collect(Collectors.toList());


        System.out.println(transformed);

    }
}