package a;

import android.view.View;

/* JADX INFO: renamed from: a.zQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2713zQ implements InterfaceC0959cv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f2893a;

    public C2713zQ(View view) {
        this.f2893a = view;
    }

    public final void a(int i) {
        boolean z = i == 0;
        View view = this.f2893a;
        if (z) {
            view.performHapticFeedback(0);
        } else if (i == 9) {
            view.performHapticFeedback(9);
        }
    }
}
