public class Sample2_18 {
    public static void main(String[] args) {

        // 使用初始化列表建立並賦值陣列
        int [] test = {80, 60, 22, 50, 75};

        // 迴圈遍歷並輸出陣列內容
        for (int i = 0; i < 5; i++) {
            System.out.println("第" + (i + 1) + "個人的分數是" + test[i] + "分");
        }
    }
}