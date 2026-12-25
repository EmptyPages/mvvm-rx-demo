package io.coderf.arklab.demo.db;

import io.coderf.arklab.common.repository.RoomRepositoryImpl;

/**
 * 人员仓库：继承 RoomRepositoryImpl 即获得 insert/delete/findAll 等
 * Completable / Single / Flowable / LiveData 全套 Rx 方法。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class PersonRepository extends RoomRepositoryImpl<Person, PersonDao> {

    public PersonRepository(PersonDao dao) {
        super(dao);
    }
}
