package io.coderf.arklab.demo.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

/**
 * 演示数据库。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
@Database(entities = {Person.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase instance;

    public static AppDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (AppDatabase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "rx-demo.db")
                            .build();
                }
            }
        }
        return instance;
    }

    public abstract PersonDao personDao();
}
