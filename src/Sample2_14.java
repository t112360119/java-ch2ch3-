import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException; // 根據 'throws IOException' 推斷加入

public class Sample2_14 {
    public static void main(String[] args) throws IOException {
        System.out.println("要跳過第幾次的處理呢? (1~10)");

        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        String str = br.readLine();
        int res = Integer.parseInt(str);

        for (int i = 1; i <= 10; i++) {

            if (i == res) {
                continue; // 條件成立則暫停目前動作，繼續做下一個迴圈
            }

            System.out.println("第" + i + "次的處理。");
        }
    }
}