package com.recapai.app;

import android.app.Service;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.IBinder;
import com.recapai.app.util.DiagnosticsLogger;

/* JADX INFO: loaded from: classes.dex */
public final class TaskRemovalWatcherService extends Service {
    public static final int $stable = 0;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        DiagnosticsLogger.INSTANCE.log("NAV", "task-removal watcher started");
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        try {
            SharedPreferences sharedPreferences = getSharedPreferences("nav_state", 0);
            String string = sharedPreferences.getString("last_route", null);
            String string2 = sharedPreferences.getString("last_project_id", null);
            sharedPreferences.edit().clear().apply();
            DiagnosticsLogger.INSTANCE.log("NAV", "task removed: nav state cleared (was route=" + string + " project=" + string2 + ")");
        } catch (Throwable unused) {
        }
        stopSelf();
        super.onTaskRemoved(intent);
    }
}
