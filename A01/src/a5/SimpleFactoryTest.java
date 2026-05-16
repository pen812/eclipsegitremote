package a5;

public class SimpleFactoryTest {
    public static void main(String[] args) {
        // 1. 工厂创建“加法”对象
        Operation addOp = OperationFactory.createOperation("+");
        System.out.println("10 + 5 = " + addOp.calculate(10, 5)); // 输出15.0

        // 2. 工厂创建“乘法”对象
        Operation mulOp = OperationFactory.createOperation("*");
        System.out.println("10 * 5 = " + mulOp.calculate(10, 5)); // 输出50.0
    }
}
