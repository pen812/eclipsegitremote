package Z;
import java.util.List;

// 泛型<T>：适配任意实体类（如 User、Product 等），提高代码复用性
public interface BaseDao<T> {
    int add(T entity);          // 新增（返回影响行数，1=成功，0=失败）
    int delete(Integer id);     // 根据 ID 删除
    int update(T entity);       // 修改
    T getById(Integer id);      // 根据 ID 查询单个对象
    List<T> listAll();          // 查询所有对象（返回列表）
}