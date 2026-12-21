package a;

import androidx.media3.common.util.Util;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: a.Eh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC0164Eh implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f357a;
    public final /* synthetic */ String b;

    public /* synthetic */ ThreadFactoryC0164Eh(String str, int i) {
        this.f357a = i;
        this.b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f357a) {
            case 0:
                Thread thread = new Thread(runnable, this.b);
                thread.setPriority(10);
                return thread;
            case 1:
                return Util.lambda$newSingleThreadExecutor$3(this.b, runnable);
            default:
                return Util.lambda$newSingleThreadScheduledExecutor$4(this.b, runnable);
        }
    }
}
