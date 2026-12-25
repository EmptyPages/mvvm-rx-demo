package io.coderf.arklab.demo.db;

import androidx.room.Dao;
import androidx.room.Query;

import java.util.List;

import io.coderf.arklab.common.annotation.RoomObservedEntity;

/**
 * 人员 DAO。
 * <p>
 * <ul>
 *   <li>{@code @RoomObservedEntity(Person.class)}：KSP 自动生成
 *       {@code PersonDaoRawQueryBridge}（@RawQuery observedEntities 桥）；</li>
 *   <li>insert / delete / update 等基础 CRUD 由父类 BaseRoomDao 的注解方法
 *       经 Room 编译器生成实现，无需手写；</li>
 *   <li>业务侧只写自定义 @Query。</li>
 * </ul>
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
@Dao
@RoomObservedEntity(Person.class)
public abstract class PersonDao extends PersonDaoRawQueryBridge {

    /** 表名，与 @Entity(tableName = "person") 一致 */
    @Override
    public String getTableName() {
        return "person";
    }

    /** 自定义查询示例：按年龄倒序 */
    @Query("SELECT * FROM person ORDER BY age DESC")
    public abstract List<Person> queryAllByAgeDesc();
}
