import java.util.ArrayList;
import java.util.List;

class PascalTriangleRow {
    public List<Integer> getRow(int indexRow) {

        if (indexRow == 0) {
            return List.of(1);
        }
        if (indexRow == 1) {
            return List.of(1, 1);
        }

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

