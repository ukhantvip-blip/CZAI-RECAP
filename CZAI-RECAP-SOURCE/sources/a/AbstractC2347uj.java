package a;

import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: renamed from: a.uj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2347uj {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, I80 i80, C1470jU c1470jU) {
        int iG;
        int iG2;
        if (c1470jU.f2011a < c1470jU.c) {
            float f = c1470jU.b;
            float f2 = c1470jU.d;
            if (f < f2 && (iG = i80.g(f)) <= (iG2 = i80.g(f2))) {
                while (true) {
                    builder.addVisibleLineBounds(i80.h(iG), i80.k(iG), i80.i(iG), i80.d(iG));
                    if (iG == iG2) {
                        break;
                    }
                    iG++;
                }
            }
        }
        return builder;
    }
}
