package com.example.bloodbank_reminder;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.*;
import android.os.Build;
import androidx.core.app.NotificationCompat;

public class ReminderReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String name = intent.getStringExtra("name");
        String date = intent.getStringExtra("date");
        int type = intent.getIntExtra("type", 0);

        String message;
        if (type == 1) {
            message = "Xin chào " + name + "! Còn 1 ngày nữa (ngày " + date + ") bạn có lịch hiến máu 💉.";
        } else if (type == 2) {
            message = "Xin chào " + name + "! Còn 3 tiếng nữa là tới lịch hiến máu của bạn vào ngày " + date + ".";
        } else {
            message = "Nhắc nhở hiến máu ngày " + date;
        }

        String channelId = "blood_donation_reminder";
        NotificationManager manager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(channelId, "Nhắc nhở hiến máu",
                    NotificationManager.IMPORTANCE_HIGH);
            manager.createNotificationChannel(channel);
        }

        Intent openApp = new Intent(context, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, openApp,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, channelId)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Nhắc nhở hiến máu")
                .setContentText(message)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_HIGH);

        manager.notify(type, builder.build());
    }
}
