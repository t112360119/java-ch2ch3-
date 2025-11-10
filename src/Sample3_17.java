public class Sample3_17
{
    public static void main(String[] args)
    {
        Car car1 = new Car();
        // car1.MAX_GAS = 30.0; // 错误：不能再赋值
        System.out.println("最大汽油量是" + car1.MAX_GAS);
    }
}