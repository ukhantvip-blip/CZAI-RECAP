package a;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class Xc0 {
    public static Ne0 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        Ne0 ne0B = Ne0.b(null, rootWindowInsets);
        Le0 le0 = ne0B.f830a;
        le0.q(ne0B);
        le0.d(view.getRootView());
        return ne0B;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i) {
        view.setScrollIndicators(i);
    }

    public static void d(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
