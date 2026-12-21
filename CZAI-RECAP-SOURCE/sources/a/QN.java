package a;

import android.graphics.Insets;
import android.media.MediaParser$InputReader;
import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class QN {
    public static /* bridge */ /* synthetic */ MediaParser$InputReader k(Object obj) {
        return (MediaParser$InputReader) obj;
    }

    public static /* synthetic */ WindowInsetsAnimation.Bounds m(Insets insets, Insets insets2) {
        return new WindowInsetsAnimation.Bounds(insets, insets2);
    }

    public static /* synthetic */ WindowInsetsAnimation n(int i, Interpolator interpolator, long j) {
        return new WindowInsetsAnimation(i, interpolator, j);
    }

    public static /* synthetic */ void s() {
    }
}
