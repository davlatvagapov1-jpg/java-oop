package basics;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BasicsTest {

    @Test
    void buttonCountsClicks() {
        Button button = new Button();
        assertEquals(1, button.click());
        assertEquals(2, button.click());
        assertEquals(2, button.getClicks());
    }

    @Test
    void balanceState() {
        Balance balance = new Balance();
        assertEquals('=', balance.state());
        balance.addLeft(3);
        assertEquals('L', balance.state());
        balance.addRight(5);
        assertEquals('R', balance.state());
        balance.addLeft(2);
        assertEquals('=', balance.state());
    }

    @Test
    void bellAlternates() {
        Bell bell = new Bell();
        assertEquals("ding", bell.sound());
        assertEquals("dong", bell.sound());
        assertEquals("ding", bell.sound());
    }

    @Test
    void separatorKeepsOrder() {
        OddEvenSeparator separator = new OddEvenSeparator();
        for (int n : new int[]{5, 2, 8, -1, 3, 0}) {
            separator.addNumber(n);
        }
        assertEquals(List.of(2, 8, 0), separator.getEven());
        assertEquals(List.of(5, -1, 3), separator.getOdd());
    }

    @Test
    void tableOperations() {
        Table table = new Table(2, 3);
        assertEquals(2, table.rows());
        assertEquals(3, table.cols());
        assertEquals(0, table.getValue(1, 2));
        table.setValue(0, 0, 6);
        table.setValue(1, 2, 3);
        assertEquals(6, table.getValue(0, 0));
        assertEquals(1.5, table.average(), 1e-9);
        assertEquals("6 0 0" + System.lineSeparator() + "0 0 3", table.toString());
    }
}
