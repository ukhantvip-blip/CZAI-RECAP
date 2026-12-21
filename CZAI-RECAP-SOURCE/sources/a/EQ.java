package a;

import android.widget.Magnifier;

/* JADX INFO: loaded from: classes.dex */
public class EQ implements CQ {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Magnifier f346a;

    public EQ(Magnifier magnifier) {
        this.f346a = magnifier;
    }

    @Override // a.CQ
    public void a(long j, float f, long j2) {
        this.f346a.show(C0761aM.d(j), C0761aM.e(j));
    }

    public final void b() {
        this.f346a.dismiss();
    }

    public final long c() {
        return AbstractC1194fx.a(this.f346a.getWidth(), this.f346a.getHeight());
    }

    public final void d() {
        this.f346a.update();
    }
}
