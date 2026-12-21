package a;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: a.Yu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0696Yu {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
