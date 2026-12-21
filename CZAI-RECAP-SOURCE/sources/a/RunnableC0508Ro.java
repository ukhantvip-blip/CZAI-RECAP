package a;

import android.os.Trace;

/* JADX INFO: renamed from: a.Ro, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0508Ro implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1066a;

    public /* synthetic */ RunnableC0508Ro(int i) {
        this.f1066a = i;
    }

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1066a) {
            case 0:
                try {
                    int i = AbstractC2540x90.f2772a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (C0430Oo.c()) {
                        C0430Oo.a().d();
                        break;
                    }
                    return;
                } finally {
                    int i2 = AbstractC2540x90.f2772a;
                    Trace.endSection();
                }
            default:
                return;
        }
    }
}
