package basics;

public class Balance {

    private long left;
    private long right;

    public void addLeft(int weight) {
        left += weight;
    }

    public void addRight(int weight) {
        right += weight;
    }

    public char state() {
        if (left == right) {
            return '=';
        }
        return right > left ? 'R' : 'L';
    }

    public void result() {
        System.out.println(state());
    }
}
