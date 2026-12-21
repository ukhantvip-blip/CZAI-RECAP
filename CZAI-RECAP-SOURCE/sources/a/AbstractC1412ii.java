package a;

import android.app.AppOpsManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import java.util.Objects;

/* JADX INFO: renamed from: a.ii, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1412ii {
    /* JADX WARN: Code duplicated, block: B:10:0x0037  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    public static Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i) {
        int iC;
        if ((i & 4) == 0 || str != null) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i & 1);
        }
        String str2 = context.getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        String packageName = context.getPackageName();
        byte b = -1;
        if (context.checkPermission(str2, iMyPid, iMyUid) != -1) {
            String strD = H8.d(str2);
            if (strD == null) {
                b = 0;
            } else if (packageName != null) {
                int iMyUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                if (iMyUid2 == iMyUid || !Objects.equals(packageName2, packageName) || Build.VERSION.SDK_INT < 29) {
                    iC = H8.c((AppOpsManager) H8.a(context, AppOpsManager.class), strD, packageName);
                } else {
                    AppOpsManager appOpsManagerC = I8.c(context);
                    iC = I8.a(appOpsManagerC, strD, Binder.getCallingUid(), packageName);
                    if (iC == 0) {
                        iC = I8.a(appOpsManagerC, strD, iMyUid, I8.b(context));
                    }
                }
                if (iC == 0) {
                    b = 0;
                } else {
                    b = -2;
                }
            } else {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(iMyUid);
                if (packagesForUid != null && packagesForUid.length > 0) {
                    packageName = packagesForUid[0];
                    int iMyUid3 = Process.myUid();
                    String packageName3 = context.getPackageName();
                    iC = iMyUid3 == iMyUid ? H8.c((AppOpsManager) H8.a(context, AppOpsManager.class), strD, packageName) : H8.c((AppOpsManager) H8.a(context, AppOpsManager.class), strD, packageName);
                    if (iC == 0) {
                        b = 0;
                    } else {
                        b = -2;
                    }
                }
            }
        }
        if (b == 0) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str2, handler);
        }
        throw new RuntimeException(LM.o("Permission ", str2, " is required by your application to receive broadcasts, please add it to your manifest"));
    }

    public static ComponentName b(Context context, Intent intent) {
        return context.startForegroundService(intent);
    }
}
