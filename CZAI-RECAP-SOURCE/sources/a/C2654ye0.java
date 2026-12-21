package a;

import android.view.WindowInsetsAnimation;

/* JADX INFO: renamed from: a.ye0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2654ye0 extends AbstractC2732ze0 {
    public final WindowInsetsAnimation d;

    public C2654ye0(WindowInsetsAnimation windowInsetsAnimation) {
        super(null, 0L);
        this.d = windowInsetsAnimation;
    }

    @Override // a.AbstractC2732ze0
    public final long a() {
        return this.d.getDurationMillis();
    }

    @Override // a.AbstractC2732ze0
    public final float b() {
        return this.d.getInterpolatedFraction();
    }

    @Override // a.AbstractC2732ze0
    public final void c(float f) {
        this.d.setFraction(f);
    }
}
