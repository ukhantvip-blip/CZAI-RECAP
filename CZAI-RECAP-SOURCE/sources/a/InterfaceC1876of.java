package a;

import androidx.compose.foundation.layout.LayoutWeightElement;

/* JADX INFO: renamed from: a.of, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1876of {
    static GH a(GH gh) {
        if (1.0f > 0.0d) {
            return gh.then(new LayoutWeightElement(AbstractC2205sx.v(1.0f, Float.MAX_VALUE), true));
        }
        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
    }
}
