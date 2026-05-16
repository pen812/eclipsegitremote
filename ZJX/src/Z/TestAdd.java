package Z;

import java.util.List;

public class TestAdd {
    public static void main(String[] args) {
        BaseDao<User> userDao = new UserDaoImpl();

        // 1. 新增
        userDao.add(new User(null, "张三", 20));

        // 2. 查询所有
        List<User> list = userDao.listAll();
        System.out.println("所有用户：" + list);

        // 3. 根据ID查询
        User user = userDao.getById(1);
        System.out.println("ID=1的用户：" + user);

        // 4. 修改
        user.setName("李四");
        user.setAge(22);
        userDao.update(user);

        // 5. 删除
        userDao.delete(1);
    }
}