package a5;

//加法运算（具体产品）
public class AddOperation implements Operation {
 @Override
 public double calculate(double num1, double num2) {
     return num1 + num2;
 }
}

//减法运算（具体产品）
class SubOperation implements Operation {
 @Override
 public double calculate(double num1, double num2) {
     return num1 - num2;
 }
}

//乘法运算（具体产品）
class MulOperation implements Operation {
 @Override
 public double calculate(double num1, double num2) {
     return num1 * num2;
 }
}
