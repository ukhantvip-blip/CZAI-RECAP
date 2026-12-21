package a;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: a.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2599y0 {
    public static final C2599y0 b;
    public static final C2599y0 c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f2814a;

    static {
        if (E0.d) {
            c = null;
            b = null;
        } else {
            c = new C2599y0(false, null);
            b = new C2599y0(true, null);
        }
    }

    public C2599y0(boolean z, CancellationException cancellationException) {
        this.f2814a = cancellationException;
    }
}
