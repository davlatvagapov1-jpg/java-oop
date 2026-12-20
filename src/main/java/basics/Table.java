package basics;

public class Table {

    private final int[][] data;

    public Table(int rows, int cols) {
        data = new int[rows][cols];
    }

    public int getValue(int row, int col) {
        return data[row][col];
    }

    public void setValue(int row, int col, int value) {
        data[row][col] = value;
    }

    public int rows() {
        return data.length;
    }

    public int cols() {
        return data.length == 0 ? 0 : data[0].length;
    }

    public double average() {
        int count = rows() * cols();
        if (count == 0) {
            return 0;
        }
        long sum = 0;
        for (int[] row : data) {
            for (int value : row) {
                sum += value;
            }
        }
        return (double) sum / count;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                if (j > 0) {
                    sb.append(' ');
                }
                sb.append(data[i][j]);
            }
            if (i < data.length - 1) {
                sb.append(System.lineSeparator());
            }
        }
        return sb.toString();
    }
}
