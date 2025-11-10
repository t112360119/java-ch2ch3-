public class Sample2_22 {
    public static void main(String[] args) {

        // 宣告一個二維整數陣列
        int [][] test;
        // 實例化：兩列 (0 和 1)，每列有 5 個元素 (0 到 4)
        test = new int[2][5];

        // 賦值給第一列 (索引 0)
        test[0][0]=80;
        test[0][1]=60;
        test[0][2]=22;
        test[0][3]=50;
        test[0][4]=75;

        // 賦值給第二列 (索引 1)
        test[1][0]=90;
        test[1][1]=55;
        test[1][2]=68;
        test[1][3]=72;
        // 注意：test[1][4] 尚未賦值，會保持預設值 0

        // 迴圈遍歷 (只遍歷到 test[1] 的長度，即 5)
        // 迴圈條件 test[1].length 應為 5，因為第二維的長度都是 5。
        for (int i = 0; i < test[1].length; i++) {
            // 假設 test[0] 是國語分數
            System.out.println("第" + (i + 1) + "個人的國語分數是" + test[0][i] + "分");
            // 假設 test[1] 是數學分數
            System.out.println("第" + (i + 1) + "個人的數學分數是" + test[1][i] + "分");
        }
    }
}