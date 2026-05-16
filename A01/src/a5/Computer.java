package a5;

//产品：电脑
public class Computer {
 // 电脑的组件
 private String cpu;
 private String ram;
 private String hardDisk;
 private String graphicsCard;

 // 私有构造，只能由建造者创建
 private Computer(Builder builder) {
     this.cpu = builder.cpu;
     this.ram = builder.ram;
     this.hardDisk = builder.hardDisk;
     this.graphicsCard = builder.graphicsCard;
 }

 // 重写toString，方便打印信息
 @Override
 public String toString() {
     return "Computer{" +
             "cpu='" + cpu + '\'' +
             ", ram='" + ram + '\'' +
             ", hardDisk='" + hardDisk + '\'' +
             ", graphicsCard='" + graphicsCard + '\'' +
             '}';
 }


 // 2. 建造者内部类
 public static class Builder {
     // 必选参数（示例：CPU是必选）
     private String cpu;
     // 可选参数
     private String ram;
     private String hardDisk;
     private String graphicsCard;

     // 构造器：传入必选参数
     public Builder(String cpu) {
         this.cpu = cpu;
     }

     // 链式调用：设置可选参数
     public Builder setRam(String ram) {
         this.ram = ram;
         return this;
     }

     public Builder setHardDisk(String hardDisk) {
         this.hardDisk = hardDisk;
         return this;
     }

     public Builder setGraphicsCard(String graphicsCard) {
         this.graphicsCard = graphicsCard;
         return this;
     }

     // 构建产品
     public Computer build() {
         return new Computer(this);
     }
 }
}
