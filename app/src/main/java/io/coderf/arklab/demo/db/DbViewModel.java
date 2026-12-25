package io.coderf.arklab.demo.db;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;

import java.util.List;

import io.coderf.arklab.common.base.BaseRxViewModel;
import kotlin.Unit;
import io.coderf.arklab.core.bean.RequestOptions;

/**
 * DB 演示 ViewModel。
 * <p>
 * 写操作用 subscribeRequest（Completable 转 Single）；
 * 列表展示直接用 findAllLiveData 透传，Room 数据变化自动刷新。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class DbViewModel extends BaseRxViewModel {

    private final PersonRepository repository;

    public DbViewModel(@NonNull Application application) {
        super(application);
        repository = new PersonRepository(AppDatabase.getInstance(application).personDao());
    }

    /** 列表 LiveData：插入/清空后自动刷新 */
    public LiveData<List<Person>> getPersons() {
        return repository.findAllLiveData();
    }

    public void insertPerson(String name, int age) {
        Person person = new Person(name, age);
        // Completable → Single，复用 subscribeRequest 的 Loading / 线程切换 / 错误 Toast
        subscribeRequest(repository.insert(person, false).toSingleDefault(person),
                RequestOptions.defaults(),
                ignored -> {
                    // 列表经 LiveData 自动刷新，无需手动处理
                    return Unit.INSTANCE;
                });
    }

    public void clearAll() {
        subscribeRequest(repository.deleteAllCount(false),
                RequestOptions.defaults(),
                ignored -> {
                    // 列表经 LiveData 自动刷新
                    return Unit.INSTANCE;
                });
    }
}
