package corejavacode;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class FindFirst {
    public static void main(String[] args) {
        List<Integer> numbers= Arrays.asList(1,3,5,13,10,12,15,18,22,24);
       Optional<Integer> obj= numbers.stream().filter(n -> n>10).skip(4).findFirst();
        System.out.println(obj.orElse(null));
//Find First
        List<Integer> number2= Arrays.asList(1,3,5,13,10,12,15,18,22,24);
        Optional<Integer> obj2= number2.stream().filter(n -> n>10).findFirst();
        System.out.println(obj2.orElse(null));
    }
}
