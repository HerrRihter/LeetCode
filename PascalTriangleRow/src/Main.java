import java.util.List;

public class Main {
    public static void main(String[] args) {
        PascalTriangleRow pascalTriangle = new PascalTriangleRow();
        List<Integer> m = pascalTriangle.getRow(6);
        System.out.println(m.toString());
    }
}