package a;

import android.os.Build;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class Ae0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC2732ze0 f150a;

    public Ae0(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f150a = new C2654ye0(QN.n(i, interpolator, j));
        } else {
            this.f150a = new C2420ve0(interpolator, j);
        }
    }
}
