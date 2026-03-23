import java.sql.SQLOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        NumberValidator positiveValidator = num-> num>0;
        System.out.println(positiveValidator.validate(0));

        NumberValidator evenValidator = num-> num%2==0;
        System.out.println(evenValidator.validate(556));

        AddNumbers addition = (x,y)->x+y;
        System.out.println(addition.add(4,9));

    }
}