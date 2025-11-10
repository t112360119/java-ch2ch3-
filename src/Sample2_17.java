public class Sample2_17 {
    public static void main(String[] args) {

        int [] test;
        test = new int[5]; // 陣列長度為 5，有效索引為 0 到 4

        // 陣列元素賦值
        test[0] = 80;
        test[1] = 60;
        test[2] = 22;
        test[3] = 50;
        test[4] = 75;

        // ⚠️ 錯誤行：索引值超過範圍
        //test[10] = 75; // 這裡會引發異常！

        // 迴圈遍歷（如果程式沒有在前一行崩潰的話）
        for (int i = 0; i < 5; i++) {
            System.out.println("第" + (i + 1) + "個人的分數是" + test[i] + "分");
        }
    }
}