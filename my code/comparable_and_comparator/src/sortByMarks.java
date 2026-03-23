import java.util.Comparator;


public class sortByMarks implements Comparator<Student> {
    public int compare(Student s1, Student s2){
        return s1.marks().compareTo(s2.marks());
    }
}

