import java.util.ArrayList;
import java.util.List;

class PascalTriangleRow {
    public List<Integer> getRow(int indexRow) {
        List<Integer> row = new ArrayList<>();
        double prev = 1;
        row.add((int) prev);
        for (int i = 1; i <= indexRow; i++) {
            double cur = prev * (indexRow - i + 1) / i;
            row.add((int) cur);
            prev = cur;
        }

        return row;
    }
}

