public class Sample3_13 {
    public static void main(String[] args)
    {
        Car car1 = new Car();
        car1.setNumGas(1234, 20.5);
        // car1.num = 1234; // 错误：无法直接存取 private 变数
        // car1.gas = 20.5; // 错误：无法直接存取 private 变数
    }
}
