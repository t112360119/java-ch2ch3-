import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException; // 根據 'throws IOException' 推斷加入

public class Sample2_8 {
    public static void main(String[] args) throws IOException {
        System.out.println("請問要選哪條路線？");
        System.out.println("請輸入一整數");

        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        String str = br.readLine();
        int res = Integer.parseInt(str);

        char ans = (res == 1) ? 'A' : 'B'; // 三元運算符

        System.out.println("選擇了" + ans + "路線");
    }
}