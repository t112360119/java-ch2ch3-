import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException; // 根據 'throws IOException' 推斷加入

public class Sample2_5 {
    public static void main(String[] args) throws IOException {
        System.out.println("請輸入一整數");

        BufferedReader br =
                new BufferedReader(new InputStreamReader(System.in));

        int num = Integer.parseInt(br.readLine());

        switch (num) {
            case 1:
            {
                System.out.println("輸入的是1");
                break;
            }
            case 2:
            {
                System.out.println("輸入的是2");
                break;
            }
            default:
            {
                System.out.println("請輸入1或2");
                break;
            }
        }
    }
}