package Z;
public class User {
     private Integer id;   // 对应表中 id 字段（主键）
     private String name;  // 对应表中 name 字段
     private Integer age;  // 对应表中 age 字段
     // 空构造器（必须，用于反射/对象实例化）
     public User() {}
     // 带参构造器（用于快速创建对象）
     public User(Integer id, String name, Integer age) {
         this.id = id;
         this.name = name;
         this.age = age;
     }
     // getter/setter 方法（用于访问和修改私有属性）
     public Integer getId() { return id; }
     public void setId(Integer id) { this.id = id; }
     public String getName() { return name; }
     public void setName(String name) { this.name = name; }
     public Integer getAge() { return age; }
     public void setAge(Integer age) { this.age = age; }
     // toString 方法（用于打印对象信息）
     @Override
     public String toString() {
         return "User{id=" + id + ", name='" + name + "', age=" + age + "}";
     }
 }