package com.example.broadcastreceiver;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "internet_logs")
public class InternetEntity {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String status;   // CONNECT یا DISCONNECT
    public String dateTime; // تاریخ و ساعت
}
