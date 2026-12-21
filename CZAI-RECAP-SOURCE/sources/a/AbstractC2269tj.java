package a;

import android.graphics.RectF;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;

/* JADX INFO: renamed from: a.tj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2269tj {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, C1470jU c1470jU) {
        EditorBoundsInfo.Builder builderI = V0.i();
        float f = c1470jU.f2011a;
        float f2 = c1470jU.b;
        float f3 = c1470jU.c;
        float f4 = c1470jU.d;
        return builder.setEditorBoundsInfo(builderI.setEditorBounds(new RectF(f, f2, f3, f4)).setHandwritingBounds(new RectF(c1470jU.f2011a, f2, f3, f4)).build());
    }
}
