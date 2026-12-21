package a;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.EdgeEffect;
import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.xo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2586xo {
    public static EdgeEffect a(Context context, AttributeSet attributeSet) {
        try {
            return new EdgeEffect(context, attributeSet);
        } catch (Throwable unused) {
            return new EdgeEffect(context);
        }
    }

    public static float b(EdgeEffect edgeEffect) {
        try {
            return edgeEffect.getDistance();
        } catch (Throwable unused) {
            return CrownDrawing.CENTER_Y_DP;
        }
    }

    public static float c(EdgeEffect edgeEffect, float f, float f2) {
        try {
            return edgeEffect.onPullDistance(f, f2);
        } catch (Throwable unused) {
            edgeEffect.onPull(f, f2);
            return CrownDrawing.CENTER_Y_DP;
        }
    }
}
