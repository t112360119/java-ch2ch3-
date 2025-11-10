public static void main(String[] args)
{
    Car car1 = new Car();
    car1.setNumGas(1234, 20.5);

    // 透過 getNum 存取私有變數
    int num = car1.getNum();
    double gas = car1.getGas();
    System.out.println("得到车号：" + num);
    System.out.println("得到汽油量：" + gas);
}