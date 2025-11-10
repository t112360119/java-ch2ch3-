// Sample3_1.java
public class Sample3_1
{
    public static void main(String[] args)
    {
        Car car1;
        car1 = new Car();
    }
}



class Car
{
    int num;
    double gas;
    public static int sum = 0;
    //public final double MAX_GAS = 50.0;
    public static final double MAX_GAS = 50.0;
    // 傳回值為 int 型态
    public int show()
    {
        System.out.println("车号是" + num);
        System.out.println("汽油量是" + gas);
        return num; // 傳回 num 的值
    }
    public double move(double hours)
    {
        System.out.println("移动" + hours + "小时。");
        gas = gas - (hours * 1); // 假设每小时消耗 1 单位汽油
        return hours;
    }


    public void setNum(int n) // 方法一
    {
        System.out.println("车号只设为" + n);
    }

    public void setNum(int n, double g) // 方法二 (多載)
    {
        System.out.println("车号设为" + n + "，汽油量设为" + g);
    }
    public Car()
    {
        this(0, 0.0); // 使用 this 呼叫另一个建構子
    }

    public Car(int n, double g)
    {
        num = n;
        gas = g;
        System.out.println("将车号设为" + num + ", 汽油量设为" + gas + "的汽车生产了。");
    }
    public void setNumGas(int num, double gas) // 参数变数名称与实例变数名称相同
    {
        this.num = num; // 使用 this.num 指向实例变数
        this.gas = gas; // 使用 this.gas 指向实例变数
        System.out.println("将车号设为" + this.num + ", 汽油量设为" + this.gas);
    }
    //private int num;
    //private double gas;

    //public void setNumGas(int n, double g)
    //{
    //    num = n;
    //    gas = g;
    //    System.out.println("将车号设为" + num + ", 汽油量设为" + gas);
    //}
    public int getNum()
    {
        return num;
    }

    public double getGas()
    {
        return gas;
    }
    public static void showSum()
    {
        System.out.println("汽车总数是" + sum);
    }
}