import java.util.ArrayList;
import java.util.List;

class PascalTriangle {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        if (numRows >= 1) {
            triangle.add(List.of(1));
        }
        if (numRows >= 2) {
            triangle.add(List.of(1, 1));
        }
        for (int i = 1; i <= numRows - 2; i++) {
            List<Integer> prevRow = triangle.get(i);
            List<Integer> newRow = new ArrayList<>();
            newRow.add(1);

            for (int j = 1; j < prevRow.size(); j++) {
                newRow.add(prevRow.get(j - 1) + prevRow.get(j));
            }

            newRow.add(1);
            triangle.add(newRow);
        }

        return triangle;
    }
}
