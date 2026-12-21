package a;

import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.jE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1454jE {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f2001a;
    public static final float b;
    public static final float c;

    static {
        a(CrownDrawing.CENTER_Y_DP);
        a(0.5f);
        f2001a = 0.5f;
        a(-1.0f);
        b = -1.0f;
        a(1.0f);
        c = 1.0f;
    }

    public static void a(float f) {
        if ((CrownDrawing.CENTER_Y_DP > f || f > 1.0f) && f != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1".toString());
        }
    }
}
