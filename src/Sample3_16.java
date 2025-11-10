public class Sample3_16
{
    public static void main(String[] args)
    {
        final int MAX_NUM = 100;
        int num = 0;

        // MAX_NUM = 200; // 错误：final 变数不能再赋值

        if (num < MAX_NUM) {
            System.out.println("在限制范围内。");
        }
    }
}