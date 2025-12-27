package com.example.broadcastreceiver;
import androidx.room.Dao;
import androidx.room.Insert;

@Dao
public interface InternetDao {

    @Insert
    void insert(InternetEntity entity);
}
