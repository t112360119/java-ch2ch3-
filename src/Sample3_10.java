public class Sample3_10
{
    public static void main(String[] args)
    {
        Car car1 = new Car();
        car1.setNum(1234);      // 呼叫只接收 int 参数的方法
        car1.setNum(4567, 10.0); // 呼叫接收 int 和 double 参数的方法
    }
}