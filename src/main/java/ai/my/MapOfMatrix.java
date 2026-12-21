package ai.my;

import java.util.Arrays;
import java.util.Map;

public class MapOfMatrix {
    public static void main(String[] args) {
        var xxx = Map.of(
                "matrix", new int[][]{
                        {1, 2},
                        {3, 4}
                }
        );

        System.out.println(xxx.get("matrix")[0][0]);   // 1
        System.out.println(xxx.get("matrix")[1][1]);   // 4
        System.out.println(Arrays.deepToString(xxx.get("matrix")));
        // [[1, 2], [3, 4]]

        // Внутренний массив изменяем
        xxx.get("matrix")[0][0] = 99;
        System.out.println(Arrays.deepToString(xxx.get("matrix")));
        // [[99, 2], [3, 4]]
    }
}
