import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class FailFastAndFailSafe {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        for (Integer num : list) {
            if (num == 2) {
//                list.add(4);   // Structural modification not allowed
            }                   // it will through exception
        }


        CopyOnWriteArrayList<Integer> list2 = new CopyOnWriteArrayList<>();

        list2.add(1);
        list2.add(2);
        list2.add(3);

        for (Integer num2 : list2) {
            if (num2 == 2) {
                list2.add(4);   // Allowed
            }
            System.out.println(num2);
        }

        System.out.println("Final List: " + list2);
    }
}
