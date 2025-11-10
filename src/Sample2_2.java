import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException; // 根據 'throws IOException' 推斷加入

public class Sample2_2 {
    public static void main(String[] args) throws IOException {
        System.out.println("請輸入一整數");

        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        int num = Integer.parseInt(br.readLine());

        if (num == 1)
            System.out.println("輸入的是1");
        System.out.println("選擇的是1"); // 注意：此行在 if 語句之外！

        System.out.println("結束處理");
    }
}