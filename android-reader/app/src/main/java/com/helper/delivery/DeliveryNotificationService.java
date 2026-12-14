package com.helper.delivery;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.app.Notification;
import android.content.SharedPreferences;

public class DeliveryNotificationService extends NotificationListenerService {

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        String pkg = sbn.getPackageName().toLowerCase();

        boolean deliveryApp =
            pkg.contains("uber") ||
            pkg.contains("glovo") ||
            pkg.contains("deliveroo") ||
            pkg.contains("bolt") ||
            pkg.contains("wolt");

        if (!deliveryApp) return;

        Notification n = sbn.getNotification();

        if (n.extras == null) return;

        String title = String.valueOf(
            n.extras.getCharSequence(Notification.EXTRA_TITLE, "")
        );

        String message = String.valueOf(
            n.extras.getCharSequence(Notification.EXTRA_BIG_TEXT,
                n.extras.getCharSequence(Notification.EXTRA_TEXT, ""))
        );

        String result = title + "\n" + message;

        getSharedPreferences("DeliveryReader", MODE_PRIVATE)
            .edit()
            .putString("latest_order", result)
            .apply();
    }
}
