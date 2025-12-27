package com.example.broadcastreceiver;
import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.example.broadcastreceiver.InternetDao;
import com.example.broadcastreceiver.InternetEntity;

@Database(entities = {InternetEntity.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;

    public abstract InternetDao internetDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "internet_db"
            ).allowMainThreadQueries().build();
        }
        return instance;
    }
}
