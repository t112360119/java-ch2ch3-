import java.lang.reflect.Array;
import java.io.IOException; // 為了 main 方法簽名完整性推斷加入

public class Sample2_16 {
    public static void main(String[] args) { // 注意：此處省略了 throws IOException

        // 1. 使用 Array.newInstance 建立一個 int 陣列，長度為 3
        int[] intArray = (int[]) Array.newInstance(int.class, 3);

        // 2. 使用 Array.set 方法設定陣列元素的值
        Array.set(intArray, 0, 123); // 索引 0 設定為 123
        Array.set(intArray, 1, 456); // 索引 1 設定為 456
        Array.set(intArray, 2, 789); // 索引 2 設定為 789

        // 3. 使用 Array.get 方法取得陣列元素的值，並輸出
        System.out.println("intArray[0] = " + Array.get(intArray, 0));
        System.out.println("intArray[1] = " + Array.get(intArray, 1));
        System.out.println("intArray[2] = " + Array.get(intArray, 2));
    }
}