package com.twin.pouls;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

public class ReminderReceiver extends BroadcastReceiver {
    public static final String CH = "pouls_rappel";

    public static void ensureChannel(Context c) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
            if (nm != null) {
                NotificationChannel ch = new NotificationChannel(CH, "Rappel du soir", NotificationManager.IMPORTANCE_HIGH);
                ch.setDescription("Rappel quotidien pour noter ton humeur");
                nm.createNotificationChannel(ch);
            }
        }
    }

    public static void show(Context c, String title, String text) {
        try {
            ensureChannel(c);
            Intent i = new Intent(c, MainActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            int flags = PendingIntent.FLAG_UPDATE_CURRENT;
            if (Build.VERSION.SDK_INT >= 23) flags |= PendingIntent.FLAG_IMMUTABLE;
            PendingIntent pi = PendingIntent.getActivity(c, 7, i, flags);

            Notification.Builder b = Build.VERSION.SDK_INT >= 26
                    ? new Notification.Builder(c, CH)
                    : new Notification.Builder(c);
            b.setContentTitle(title)
             .setContentText(text)
             .setSmallIcon(R.drawable.ic_launcher)
             .setAutoCancel(true)
             .setContentIntent(pi);

            NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
            if (nm != null) nm.notify(7, b.build());
        } catch (Exception e) {
        }
    }

    @Override
    public void onReceive(Context c, Intent i) {
        show(c, "Pouls", "Tu n'as pas encore note ta journee. Trente secondes, pas plus.");
    }
}
