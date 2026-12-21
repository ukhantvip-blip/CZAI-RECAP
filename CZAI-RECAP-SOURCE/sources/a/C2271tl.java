package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.recapai.app.ui.theme.CrownDrawing;

/* JADX INFO: renamed from: a.tl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2271tl extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2578a;
    public final /* synthetic */ C2349ul b;
    public final /* synthetic */ ViewPropertyAnimator c;
    public final /* synthetic */ View d;
    public final /* synthetic */ C2505wl e;

    public /* synthetic */ C2271tl(C2505wl c2505wl, C2349ul c2349ul, ViewPropertyAnimator viewPropertyAnimator, View view, int i) {
        this.f2578a = i;
        this.e = c2505wl;
        this.b = c2349ul;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2578a) {
            case 0:
                this.c.setListener(null);
                View view = this.d;
                view.setAlpha(1.0f);
                view.setTranslationX(CrownDrawing.CENTER_Y_DP);
                view.setTranslationY(CrownDrawing.CENTER_Y_DP);
                C2349ul c2349ul = this.b;
                androidx.recyclerview.widget.g gVar = c2349ul.f2628a;
                C2505wl c2505wl = this.e;
                c2505wl.c(gVar);
                c2505wl.r.remove(c2349ul.f2628a);
                c2505wl.i();
                break;
            default:
                this.c.setListener(null);
                View view2 = this.d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(CrownDrawing.CENTER_Y_DP);
                view2.setTranslationY(CrownDrawing.CENTER_Y_DP);
                C2349ul c2349ul2 = this.b;
                androidx.recyclerview.widget.g gVar2 = c2349ul2.b;
                C2505wl c2505wl2 = this.e;
                c2505wl2.c(gVar2);
                c2505wl2.r.remove(c2349ul2.b);
                c2505wl2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f2578a) {
            case 0:
                androidx.recyclerview.widget.g gVar = this.b.f2628a;
                this.e.getClass();
                break;
            default:
                androidx.recyclerview.widget.g gVar2 = this.b.b;
                this.e.getClass();
                break;
        }
    }
}
