public class Sample3_15
{
    public static void main(String[] args)
    {
        Car car1 = new Car();
        Car car2 = new Car();

        // 透過类名直接存取靜态变数
        Car.showSum(); // 輸出 2

        Car car3 = new Car();
        Car.showSum(); // 輸出 3
    }
}