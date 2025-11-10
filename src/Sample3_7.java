public class Sample3_7
{
    public static void main(String[] args)
    {
        Car car1 = new Car();
        car1.setNumGas(1234, 20.5);

        // 呼叫 move 方法，传入 int 型态的参数 5
        double result = car1.move(5);
        System.out.println("移动" + result + "小时的燃料消耗是" + car1.gas);
    }
}