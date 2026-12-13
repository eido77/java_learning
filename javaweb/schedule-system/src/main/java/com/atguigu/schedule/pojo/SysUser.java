package com.atguigu.schedule.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/*
 * 1.实体类的类名和表格名称应该对应
 * 2.实体类的属性名和表格的列名应该对应
 * 3.每个属性必须是私有的
 * 4.每个属性都应该具备getter setter
 * 5.必须具备无参构造器
 * 6.应该实现序列化接口（缓存、分布式项目数据传递 可能会将对象序列化）
 *   序列化 = 把内存里的对象变成一串字节（可以写进文件、通过网络发送、放进缓存）；
 *   Serializable 是"标记接口"，里面一个方法都没有，只是给 JVM 看的标签，意思是"这个类的对象允许被序列化"。
 * 7.应该重写类的hashCode和equals方法
 * 8.toString是否重写都可以
 *
 * 使用Lombok生成这些内容的getter、setter、全参构造、无参构造、hashCode、equals
 * Lombok使用步骤
 *   1.检查idea是否已经安装了Lombok插件
 *   2.检查是否勾选了enable annotation processing
 *   3.导入Lombok依赖
 *   4.在实体类上添加注解
 */
// 参数顺序就是字段的声明顺序
@AllArgsConstructor // 添加全参构造
@NoArgsConstructor // 添加无参构造
@Data // getter setter equals hashCode toString
//@Getter
//@Setter
//@EqualsAndHashCode
//@ToString
public class SysUser implements Serializable {
    // 属性用包装类 Integer 而不是 int：未赋值时是 null 而不是 0，能区分"还没有值"，也能对应数据库中可为 NULL 的列。
    private Integer uid;
    private String username;
    private String userPwd;
}
