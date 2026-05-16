package a5;

public class BuilderTest {
    public static void main(String[] args) {
        // 分步构建电脑（链式调用）
        Computer gamingPC = new Computer.Builder("Intel i9-13900K")
                .setRam("32GB DDR5")
                .setHardDisk("1TB SSD")
                .setGraphicsCard("RTX 4090")
                .build();

        // 打印电脑信息
        System.out.println("游戏电脑配置：" + gamingPC);
    }
}