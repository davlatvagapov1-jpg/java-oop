package basics;

public class Button {

    private int clicks;

    public int click() {
        clicks++;
        System.out.println("Количество нажатий: " + clicks);
        return clicks;
    }

    public int getClicks() {
        return clicks;
    }
}
