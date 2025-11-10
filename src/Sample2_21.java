import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;

public class Sample2_21 {
    public static void main(String[] args) throws IOException {
        System.out.println("請輸入5個人的分數");

        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        // ⚠️ 注意：這裡使用 Integer 物件陣列，而不是基本型別 int 陣列
        Integer test[] = new Integer[5];

        // 依序讀入數字 (Read Input)
        for (int i = 0; i < test.length; i++) {
            String str = br.readLine();
            // Integer.parseInt(str) 返回基本型別 int，會自動裝箱為 Integer 物件
            test[i] = Integer.parseInt(str);
        }

        // 使用 Arrays.sort 搭配 Collections.reverseOrder() 進行降序排序
        Arrays.sort(test, Collections.reverseOrder());

        // 輸出排序後的陣列
        for (int i = 0; i < test.length; i++) {
            System.out.println("第" + (i + 1) + "名的分數是" + test[i]);
        }
    }
}