package io.coderf.arklab.common.bean;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.UUID;

/**
 * Room 实体基类（教学版简化：原版继承 BaseObservable 并依赖 StringUtil，
 * 此处改为纯 POJO + Room 注解，主键默认 UUID）。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 * @created 2024/11/6 13:29
 */
@Entity
public abstract class BaseDaoBean {

    // 用于标识表中的主键
    @PrimaryKey
    @NonNull
    private String id = UUID.randomUUID().toString();

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }
}
