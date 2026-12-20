package basics;

public class Bell {

    private boolean ding = true;

    public String sound() {
        String word = ding ? "ding" : "dong";
        ding = !ding;
        System.out.println(word);
        return word;
    }
}
