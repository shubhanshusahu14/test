import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static java.util.stream.Collectors.toList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
@FunctionalInterface
interface subtract{
    Integer sub(int a , int b);
};

@FunctionalInterface
interface validateNo{
    boolean valid(int a);
}

record users(String name, Integer age){

}

record employee(String id, Integer salary){
    public employee{
        if(salary<=19) throw new IllegalArgumentException("Salary must be greater than 18");
    }

}



public class Main {
    public static void main(String[] args) throws InterruptedException {

        subtract subtraction = (x,y)->x-y;
        System.out.println(subtraction.sub(9,4));

        validateNo vali = (x)-> x%2==0;
        System.out.println(vali.valid(556));

        Runnable r = ()->{
            for(int i=0;i<4;i++){
                System.out.println("hello world");
            }
        };

        Thread th = new Thread(r);
        th.start();
        th.join();

        Thread t = new Thread(()->{
            for(int i=0;i<4;i++){
                System.out.println("hello world");
            }
        });

        List<String> lis = new ArrayList<>(List.of("Rohan","Mohan","Sohan","Alice","Harry"));
        boolean allStartWithCapital = lis.stream()
                .allMatch(s -> Character.isUpperCase(s.charAt(0)));
        System.out.println("All names start with capital letter: " + allStartWithCapital);

        List<String> allStart = lis.stream()
                .filter(s -> Character.isUpperCase(s.charAt(0)))
                        .toList();
        System.out.println(allStart);

        List<users> l = new ArrayList<>(List.of(new users("Rohan",37),
                                            new users("Sohan",28),
                                            new users("Mohan",21),
                                            new users("Harry",17)));
            List<users> nl = l.stream()
                    .filter(u-> u.age()>=18)
                    .map(u-> new users(u.name().toUpperCase(),u.age()))
                    .sorted(Comparator.comparing(users::name))
                    .toList();

            nl.forEach(System.out::println);


    }
}