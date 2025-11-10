import java.io.IOException; // 根據習慣推測，通常有 main 方法會補上

public class Sample2_9 {
    public static void main(String[] args) throws IOException {
        // 程式碼中省略了 BufferedReader 相關的 import 和宣告，
        // 但為了程式完整性，如果之前系列範例都包含，這裡或許也需要，
        // 不過根據圖片只提取可見部分：

        for (int i = 1; i <= 5; i++) {
            System.out.println("第" + i + "次的迴圈");
        }

        System.out.println("迴圈結束");
    }
}