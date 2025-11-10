public class Sample2_10 {
    public static void main(String[] args) {
        // 為了程式碼的簡潔性，這裡沒有加入 try-catch 或 throws IOException，
        // 因為程式碼本身不涉及需要 IOException 的操作（沒有使用 BufferedReader 或其他 IO 類別）。

        int i = 1;
        while (i <= 5) {
            System.out.println("第" + i + "次的迴圈");
            i++;
        }

        System.out.println("迴圈結束");
    }
}