package a;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.recapai.app.R;
import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.ve0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2420ve0 extends AbstractC2732ze0 {
    public static final PathInterpolator d = new PathInterpolator(CrownDrawing.CENTER_Y_DP, 1.1f, CrownDrawing.CENTER_Y_DP, 1.0f);
    public static final InterpolatorC0432Oq e = new InterpolatorC0432Oq(InterpolatorC0432Oq.c);
    public static final DecelerateInterpolator f = new DecelerateInterpolator();

    public static void d(Ae0 ae0, View view) {
        RunnableC0310Jx runnableC0310JxI = i(view);
        if (runnableC0310JxI != null) {
            runnableC0310JxI.b(ae0);
            if (runnableC0310JxI.b == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                d(ae0, viewGroup.getChildAt(i));
            }
        }
    }

    public static void e(View view, WindowInsets windowInsets, boolean z) {
        RunnableC0310Jx runnableC0310JxI = i(view);
        if (runnableC0310JxI != null) {
            runnableC0310JxI.f632a = windowInsets;
            if (!z) {
                z = true;
                runnableC0310JxI.d = true;
                runnableC0310JxI.e = true;
                if (runnableC0310JxI.b != 0) {
                    z = false;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i), windowInsets, z);
            }
        }
    }

    public static void f(View view, Ne0 ne0) {
        RunnableC0310Jx runnableC0310JxI = i(view);
        if (runnableC0310JxI != null) {
            Qe0 qe0 = runnableC0310JxI.c;
            Qe0.a(qe0, ne0);
            if (qe0.r) {
                ne0 = Ne0.b;
            }
            if (runnableC0310JxI.b == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), ne0);
            }
        }
    }

    public static void g(View view) {
        RunnableC0310Jx runnableC0310JxI = i(view);
        if (runnableC0310JxI != null) {
            runnableC0310JxI.d = false;
            if (runnableC0310JxI.b == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i));
            }
        }
    }

    public static WindowInsets h(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static RunnableC0310Jx i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof ViewOnApplyWindowInsetsListenerC2342ue0) {
            return ((ViewOnApplyWindowInsetsListenerC2342ue0) tag).f2623a;
        }
        return null;
    }
}
