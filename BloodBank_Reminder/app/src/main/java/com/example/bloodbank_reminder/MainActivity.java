package com.example.bloodbank_reminder;

import android.app.AlarmManager;
import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private EditText edtName, edtDate;
    private Button btnSetReminder;
    private Calendar selectedDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        edtDate = findViewById(R.id.edtDate);
        btnSetReminder = findViewById(R.id.btnSetReminder);

        selectedDate = Calendar.getInstance();

        edtDate.setOnClickListener(v -> {
            Calendar now = Calendar.getInstance();
            new DatePickerDialog(this, (view, year, month, day) -> {
                selectedDate.set(year, month, day, 9, 0, 0); // mặc định 9h sáng
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                edtDate.setText(sdf.format(selectedDate.getTime()));
            }, now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH)).show();
        });

        btnSetReminder.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            if (name.isEmpty() || edtDate.getText().toString().isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ tên và ngày!", Toast.LENGTH_SHORT).show();
                return;
            }

            Calendar now = Calendar.getInstance();

            // 🔔 Nhắc trước 1 ngày
            Calendar remindDayBefore = (Calendar) selectedDate.clone();
            remindDayBefore.add(Calendar.DAY_OF_YEAR, -1);

            if (remindDayBefore.after(now)) {
                setAlarm(remindDayBefore, name, edtDate.getText().toString(), 1);
            }

            // 🔔 Nhắc trước 3 tiếng
            Calendar remind3Hours = (Calendar) selectedDate.clone();
            remind3Hours.add(Calendar.HOUR_OF_DAY, -3);

            if (remind3Hours.after(now)) {
                setAlarm(remind3Hours, name, edtDate.getText().toString(), 2);
            }

            Toast.makeText(this, "Đã đặt nhắc nhở (trước 1 ngày & 3 tiếng)!", Toast.LENGTH_SHORT).show();
        });
    }

    private void setAlarm(Calendar time, String name, String date, int requestCode) {
        Intent intent = new Intent(this, ReminderReceiver.class);
        intent.putExtra("name", name);
        intent.putExtra("date", date);
        intent.putExtra("type", requestCode);

        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                this, requestCode, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        alarmManager.setExact(AlarmManager.RTC_WAKEUP, time.getTimeInMillis(), pendingIntent);
    }
}
