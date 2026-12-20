package basics;

import java.util.ArrayList;
import java.util.List;

public class OddEvenSeparator {

    private final List<Integer> evenNumbers = new ArrayList<>();
    private final List<Integer> oddNumbers = new ArrayList<>();

    public void addNumber(int number) {
        if (number % 2 == 0) {
            evenNumbers.add(number);
        } else {
            oddNumbers.add(number);
        }
    }

    public void even() {
        System.out.println(evenNumbers);
    }

    public void odd() {
        System.out.println(oddNumbers);
    }

    public List<Integer> getEven() {
        return List.copyOf(evenNumbers);
    }

    public List<Integer> getOdd() {
        return List.copyOf(oddNumbers);
    }
}
