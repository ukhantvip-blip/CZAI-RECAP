package a;

import android.os.Process;

/* JADX INFO: renamed from: a.rW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2095rW extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2448a;

    public C2095rW(Runnable runnable, String str, int i) {
        super(runnable, str);
        this.f2448a = i;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f2448a);
        super.run();
    }
}
