import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Patient {
    String name;
    int severity; // 10 = Critical, 1 = Minor
    int ticketNumber; // Sequential arrival number

    public Patient(String name, int severity, int ticketNumber) {
        this.name = name;
        this.severity = severity;
        this.ticketNumber = ticketNumber;
    }

    @Override
    public String toString() {
        return "Patient: " + name + " (Severity: " + severity + ")";
    }
}


public class Main {
    public static void main(String[] args) {

        List<Patient> list = new ArrayList<>(List.of(
                new Patient("Rohan", 3, 1),
                new Patient("Mohan", 1, 2),
                new Patient("Sohan", 3, 3),
                new Patient("Alice", 10, 4),
                new Patient("Harry", 10, 5)
        ));

        List<Patient> newList = list.stream()
                .sorted(
                        (p1,p2)->{
                            if(p1.severity != p2.severity){
                                return Integer.compare(p2.severity,p1.severity);
                            }
                            return Integer.compare(p1.ticketNumber,p2.ticketNumber);
                        }
                )
                .toList();
        newList.forEach(System.out::println);




// using of priority queue to handle patient dynamically

        Comparator<Patient> comparator = (p1,p2)->{
            if(p1.severity != p2.severity){
                return Integer.compare(p2.severity,p1.severity);
            }
            return Integer.compare(p1.ticketNumber,p2.ticketNumber);
        };

        PriorityQueue<Patient> queue = new PriorityQueue<>(comparator);

        queue.add(new Patient("rohan",10,1));
        queue.add(new Patient("mohan",8,2));

        while(!queue.isEmpty()){
            System.out.println(queue.poll());
        }



    }
}