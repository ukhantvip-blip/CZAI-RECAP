package a;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: a.ze0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2732ze0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2907a;
    public final Interpolator b;
    public final long c;

    public AbstractC2732ze0(Interpolator interpolator, long j) {
        this.b = interpolator;
        this.c = j;
    }

    public long a() {
        return this.c;
    }

    public float b() {
        Interpolator interpolator = this.b;
        return interpolator != null ? interpolator.getInterpolation(this.f2907a) : this.f2907a;
    }

    public void c(float f) {
        this.f2907a = f;
    }
}
