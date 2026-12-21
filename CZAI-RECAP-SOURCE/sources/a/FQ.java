package a;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: loaded from: classes.dex */
public final class FQ implements DQ {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FQ f402a = new FQ();

    @Override // a.DQ
    public final CQ a(View view, boolean z, long j, float f, float f2, boolean z2, InterfaceC1028dm interfaceC1028dm, float f3) {
        return new EQ(new Magnifier(view));
    }

    @Override // a.DQ
    public final boolean b() {
        return false;
    }
}
