package io.coderf.arklab.demo.db;

import androidx.room.Entity;
import androidx.room.Ignore;

import io.coderf.arklab.common.bean.BaseDaoBean;

/**
 * 人员实体：继承 BaseDaoBean 复用 UUID 主键。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
@Entity(tableName = "person")
public class Person extends BaseDaoBean {

    private String name = "";
    private int age = 0;

    /** Room 需要的无参构造 */
    public Person() {
    }

    /** 业务便捷构造；Room 持久化走无参构造 */
    @Ignore
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
