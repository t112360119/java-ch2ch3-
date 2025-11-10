public class Sample3_5
{
    public static void main(String[] args)
    {
        Car car1 = new Car();
        car1.setNumGas(1234, 20.5);

        // 呼叫 show 方法，将传回值指定给 num
        int num = car1.show();
        System.out.println("从 show 方法传回了" + num);
    }
}