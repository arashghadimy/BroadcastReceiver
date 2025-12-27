package com.example.broadcastreceiver;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;



public class MainActivity extends AppCompatActivity {

    EditText edtStatus, edtTime;
    NetworkReceiver receiver;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtStatus = findViewById(R.id.edtStatus);
        edtTime   = findViewById(R.id.edtTime);

        db = AppDatabase.getInstance(this);

        showSystemTime();

        receiver = new NetworkReceiver(isConnected -> {
            if (isConnected) {
                edtStatus.setText("اینترنت وصل است");
                saveToDb("CONNECT");
            } else {
                edtStatus.setText("اینترنت قطع است");
                saveToDb("DISCONNECT");
            }
        });
    }

    private void showSystemTime() {
        String time = new SimpleDateFormat(
                "yyyy/MM/dd - HH:mm:ss",
                Locale.getDefault()
        ).format(new Date());

        edtTime.setText(time);
    }

    private void saveToDb(String status) {
        InternetEntity entity = new InternetEntity();
        entity.status = status;
        entity.dateTime = new SimpleDateFormat(
                "yyyy/MM/dd - HH:mm:ss",
                Locale.getDefault()
        ).format(new Date());

        db.internetDao().insert(entity);
    }

    @Override
    protected void onResume() {
        super.onResume();
        registerReceiver(receiver,
                new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION));
    }

    @Override
    protected void onPause() {
        super.onPause();
        unregisterReceiver(receiver);
    }
}
