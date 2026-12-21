package a;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: a.Fh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0190Fh {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
