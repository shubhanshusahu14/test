import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Integer> salary = new ArrayList<>();

        salary.add(7800);
        salary.add(2300);
        salary.add(4900);
        salary.add(6700);
        salary.add(3200);

        long output = salary.stream()
                            .filter((Integer sal) -> sal > 5000)
                            .count();
        System.out.println(output);


        Integer[] bonusArray = {3000, 4000, 9000, 1000};
        //M1
        Stream<Integer> streamFromIntegerArray = Arrays.stream(bonusArray);
        streamFromIntegerArray.forEach(System.out::println);

        //M2
        Arrays.stream(bonusArray).forEach(System.out::println);


        //collectors

        List<user> empList = List.of(
                new user(1,"rohan"),
                new user(2,"mohan"),
                new user(3,"sohan")
        );

        Map<Integer,String> empMap = empList.stream()
                .collect(Collectors.toMap(
                        user::getID,
                        user::getName
                ));

        empMap.forEach((k,v)->System.out.println(k+"->"+v));

    }
}