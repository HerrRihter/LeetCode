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
        for (int i = 3; i <= numRows; i++) {
        }
        return triangle;
    }
}
