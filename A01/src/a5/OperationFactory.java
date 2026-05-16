package a5;

//运算工厂（简单工厂）
public class OperationFactory {
 // 根据运算类型，创建对应的运算对象
 public static Operation createOperation(String operator) {
     Operation operation = null;
     switch (operator) {
         case "+":
             operation = new AddOperation();
             break;
         case "-":
             operation = new SubOperation();
             break;
         case "*":
             operation = new MulOperation();
             break;
         default:
             throw new IllegalArgumentException("不支持的运算类型：" + operator);
     }
     return operation;
 }
}
