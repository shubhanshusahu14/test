import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    ArrayList<Student> studentList = new ArrayList<>(List.of(new Student(3, "Rohan",53),
                                                            new Student(2,"Mohan",74)));
    studentList.add(new Student(1,"Sohan",89));


    Collections.sort(studentList);

    System.out.println("this is sort by comparable interface");
    for(Student s: studentList){
        System.out.println(s.rollNO() +" "+ s.name() +" "+ s.marks());
    }


    Collections.sort(studentList,new sortByMarks());

    System.out.println("this is sort by marks with comparator interface");
    for(Student s: studentList){
        System.out.println(s.rollNO() +" "+ s.name() +" "+ s.marks());
    }

    Collections.sort(studentList,(s1,s2)->s1.name().compareTo(s2.name()));
    System.out.println("this is sort by name with comparator interface");
    for(Student s: studentList){
        System.out.println(s.rollNO() +" "+ s.name() +" "+ s.marks());
    }

    }
}