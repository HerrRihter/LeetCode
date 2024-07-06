import java.util.List;

public class Main {
    public static void main(String[] args) {
        PascalTriangle pascalTriangle = new PascalTriangle();
        List<List<Integer>> m = pascalTriangle.generate(4);
        System.out.println(m.toString());cv
    }
}
