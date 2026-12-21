package a;

import android.view.View;
import com.recapai.app.R;
import java.util.Objects;

/* JADX INFO: renamed from: a.ad0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0782ad0 {
    public static void a(View view, InterfaceC1018dd0 interfaceC1018dd0) {
        G10 g10 = (G10) view.getTag(R.id.tag_unhandled_key_listeners);
        if (g10 == null) {
            g10 = new G10();
            view.setTag(R.id.tag_unhandled_key_listeners, g10);
        }
        Objects.requireNonNull(interfaceC1018dd0);
        View.OnUnhandledKeyEventListener zc0 = new Zc0();
        g10.put(interfaceC1018dd0, zc0);
        view.addOnUnhandledKeyEventListener(zc0);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, InterfaceC1018dd0 interfaceC1018dd0) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        G10 g10 = (G10) view.getTag(R.id.tag_unhandled_key_listeners);
        if (g10 == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) g10.get(interfaceC1018dd0)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i) {
        return (T) view.requireViewById(i);
    }

    public static void g(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, T9 t9) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }
}
