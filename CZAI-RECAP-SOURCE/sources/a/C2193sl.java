package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.sl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2193sl extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.g f2521a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ViewPropertyAnimator e;
    public final /* synthetic */ C2505wl f;

    public C2193sl(C2505wl c2505wl, androidx.recyclerview.widget.g gVar, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
        this.f = c2505wl;
        this.f2521a = gVar;
        this.b = i;
        this.c = view;
        this.d = i2;
        this.e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.b;
        View view = this.c;
        if (i != 0) {
            view.setTranslationX(CrownDrawing.CENTER_Y_DP);
        }
        if (this.d != 0) {
            view.setTranslationY(CrownDrawing.CENTER_Y_DP);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.e.setListener(null);
        C2505wl c2505wl = this.f;
        androidx.recyclerview.widget.g gVar = this.f2521a;
        c2505wl.c(gVar);
        c2505wl.p.remove(gVar);
        c2505wl.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f.getClass();
    }
}
