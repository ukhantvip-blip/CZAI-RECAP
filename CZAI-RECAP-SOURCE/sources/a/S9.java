package a;

import android.view.autofill.AutofillManager;

/* JADX INFO: loaded from: classes.dex */
public final class S9 extends AutofillManager.AutofillCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S9 f1092a = new S9();

    public final void a(C2451w4 c2451w4) {
        c2451w4.c.registerCallback(this);
    }

    public final void b(C2451w4 c2451w4) {
        c2451w4.c.unregisterCallback(this);
    }
}
