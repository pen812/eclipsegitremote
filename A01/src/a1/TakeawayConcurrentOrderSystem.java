package a1;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * 外卖平台并发下单系统（解决超卖、数据不一致问题）
 */
public class TakeawayConcurrentOrderSystem {

    // 订单存储（模拟数据库）
    private static final List<Order> ORDER_LIST = new ArrayList<>();

    public static void main(String[] args) {
        // 1. 初始化共享资源：商品（单价50元，初始库存3件）
        Goods milkTea = new Goods("珍珠奶茶", 50, 3);
        // 2. 初始化3个用户（余额分别为100、80、60元）
        User user1 = new User("用户A", 100);
        User user2 = new User("用户B", 80);
        User user3 = new User("用户C", 60);
        User user4 = new User("用户D", 120); // 第4个用户（测试库存不足阻塞）

        // 3. 创建4个下单线程（模拟并发下单）
        Thread orderThread1 = new OrderThread(user1, milkTea);
        Thread orderThread2 = new OrderThread(user2, milkTea);
        Thread orderThread3 = new OrderThread(user3, milkTea);
        Thread orderThread4 = new OrderThread(user4, milkTea);

        // 4. 创建补货线程（延迟3秒补货2件，测试阻塞线程唤醒）
        Thread replenishThread = new ReplenishStockThread(milkTea, 2);

        // 5. 启动所有线程
        orderThread1.start();
        orderThread2.start();
        orderThread3.start();
        orderThread4.start();
        replenishThread.start();
    }

    // ------------------------------ 共享资源类 ------------------------------
    /**
     * 商品类（共享资源：库存）
     */
    static class Goods {
        private String name;       // 商品名称
        private int price;         // 单价
        private int stock;         // 库存（核心共享资源）

        public Goods(String name, int price, int stock) {
            this.name = name;
            this.price = price;
            this.stock = stock;
        }

        // 减库存（同步方法，保证线程安全）
        public synchronized void deductStock(int num) {
            if (stock >= num) {
                stock -= num;
                System.out.printf("[%s] 库存扣减成功，剩余库存：%d%n", name, stock);
            }
        }

        // 加库存（同步方法，供补货线程调用）
        public synchronized void addStock(int num) {
            stock += num;
            System.out.printf("[%s] 商家补货成功，新增库存：%d，当前库存：%d%n", name, num, stock);
            notifyAll(); // 补货后唤醒所有等待的下单线程
        }

        // Getter（库存访问需保证线程安全，此处简化用synchronized修饰）
        public synchronized int getStock() {
            return stock;
        }

        public String getName() {
            return name;
        }

        public int getPrice() {
            return price;
        }
    }

    /**
     * 用户类（共享资源：余额）
     */
    static class User {
        private String username;   // 用户名
        private int balance;       // 余额（核心共享资源）

        public User(String username, int balance) {
            this.username = username;
            this.balance = balance;
        }

        // 扣余额（同步方法，保证线程安全）
        public synchronized void deductBalance(int amount) {
            if (balance >= amount) {
                balance -= amount;
                System.out.printf("[%s] 余额扣减成功，消费：%d，剩余余额：%d%n", username, amount, balance);
            }
        }

        // Getter
        public synchronized int getBalance() {
            return balance;
        }

        public String getUsername() {
            return username;
        }
    }

    /**
     * 订单类（存储下单结果）
     */
    static class Order {
        private String orderId;    // 订单号（唯一）
        private String username;   // 下单用户
        private String goodsName;  // 商品名称
        private int price;         // 订单金额
        private String status;     // 订单状态（成功/失败）

        public Order(String username, String goodsName, int price, String status) {
            this.orderId = UUID.randomUUID().toString().substring(0, 8); // 生成短订单号
            this.username = username;
            this.goodsName = goodsName;
            this.price = price;
            this.status = status;
        }

        @Override
        public String toString() {
            return String.format("订单号：%s | 用户：%s | 商品：%s | 金额：%d | 状态：%s",
                    orderId, username, goodsName, price, status);
        }
    }

    // ------------------------------ 线程类 ------------------------------
    /**
     * 下单线程（处理用户并发下单）
     */
    static class OrderThread extends Thread {
        private User user;
        private Goods goods;

        public OrderThread(User user, Goods goods) {
            this.user = user;
            this.goods = goods;
            this.setName("下单线程-" + user.getUsername()); // 线程命名，便于日志查看
        }

        @Override
        public void run() {
            System.out.printf("[%s] 发起下单请求，商品：%s，单价：%d，用户余额：%d%n",
                    Thread.currentThread().getName(), goods.getName(), goods.getPrice(), user.getBalance());

            // 同步代码块：保证“校验→扣余额→减库存→生成订单”原子操作
            synchronized (goods) { // 以商品为锁对象，同一商品的下单线程互斥
                try {
                    // 1. 校验余额和库存
                    while (true) {
                        if (user.getBalance() < goods.getPrice()) {
                            System.out.printf("[%s] 下单失败：余额不足！%n", Thread.currentThread().getName());
                            ORDER_LIST.add(new Order(user.getUsername(), goods.getName(), goods.getPrice(), "失败（余额不足）"));
                            break;
                        }
                        if (goods.getStock() <= 0) {
                            System.out.printf("[%s] 下单失败：库存不足，进入等待队列...%n", Thread.currentThread().getName());
                            goods.wait(); // 库存不足，线程阻塞（释放锁）
                        } else {
                            // 2. 扣余额、减库存
                            user.deductBalance(goods.getPrice());
                            goods.deductStock(1);
                            // 3. 生成订单（模拟数据库插入）
                            Order successOrder = new Order(user.getUsername(), goods.getName(), goods.getPrice(), "成功");
                            ORDER_LIST.add(successOrder);
                            System.out.printf("[%s] 下单成功！%s%n", Thread.currentThread().getName(), successOrder);
                            break;
                        }
                    }
                } catch (InterruptedException e) {
                    System.out.printf("[%s] 下单中断：%s%n", Thread.currentThread().getName(), e.getMessage());
                    Thread.currentThread().interrupt(); // 恢复中断状态
                }
            }
        }
    }

    /**
     * 补货线程（模拟商家补货，唤醒等待的下单线程）
     */
    static class ReplenishStockThread extends Thread {
        private Goods goods;
        private int replenishNum;

        public ReplenishStockThread(Goods goods, int replenishNum) {
            this.goods = goods;
            this.replenishNum = replenishNum;
            this.setName("补货线程");
        }

        @Override
        public void run() {
            try {
                // 延迟3秒补货（模拟商家备货时间）
                Thread.sleep(3000);
                synchronized (goods) { // 持有商品锁，保证补货和唤醒的原子性
                    goods.addStock(replenishNum);
                }
            } catch (InterruptedException e) {
                System.out.printf("[%s] 补货中断：%s%n", Thread.currentThread().getName(), e.getMessage());
            }
        }
    }
}