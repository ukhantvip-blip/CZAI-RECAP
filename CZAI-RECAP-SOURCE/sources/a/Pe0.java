package a;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public final class Pe0 extends Yb0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowInsetsController f944a;
    public final Window b;

    public Pe0(Window window) {
        this.f944a = window.getInsetsController();
        this.b = window;
    }

    @Override // a.Yb0
    public final void f(boolean z) {
        Window window = this.b;
        if (z) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f944a.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f944a.setSystemBarsAppearance(0, 16);
    }

    @Override // a.Yb0
    public final void g(boolean z) {
        Window window = this.b;
        if (z) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f944a.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f944a.setSystemBarsAppearance(0, 8);
    }
}
