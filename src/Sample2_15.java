public class Sample2_15 {
    public static void main(String[] args) {

        // ① 陣列變數宣告
        int [] test;
        // ② 陣列實例化（指定長度為 5）
        test = new int[5];

        // 陣列元素賦值
        test[0] = 80;
        test[1] = 60;
        test[2] = 22;
        test[3] = 50;
        test[4] = 75;

        // 迴圈遍歷並輸出陣列內容
        for (int i = 0; i < 5; i++) {
            System.out.println("第" + (i + 1) + "個人的分數是" + test[i] + "分");
        }
    }
}