package a;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final class Oe0 extends Yb0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Window f885a;

    public Oe0(Window window) {
        this.f885a = window;
    }

    @Override // a.Yb0
    public final void f(boolean z) {
        Window window = this.f885a;
        if (!z) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-17));
        } else {
            window.clearFlags(androidx.media3.common.C.BUFFER_FLAG_FIRST_SAMPLE);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 16);
        }
    }

    @Override // a.Yb0
    public final void g(boolean z) {
        Window window = this.f885a;
        if (!z) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } else {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
        }
    }
}
