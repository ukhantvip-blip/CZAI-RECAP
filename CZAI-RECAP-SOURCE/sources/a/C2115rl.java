package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: a.rl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2115rl extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2463a = 1;
    public final /* synthetic */ androidx.recyclerview.widget.g b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ViewPropertyAnimator d;
    public final /* synthetic */ C2505wl e;

    public C2115rl(C2505wl c2505wl, androidx.recyclerview.widget.g gVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.e = c2505wl;
        this.b = gVar;
        this.d = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f2463a) {
            case 1:
                this.c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2463a) {
            case 0:
                this.d.setListener(null);
                this.c.setAlpha(1.0f);
                C2505wl c2505wl = this.e;
                androidx.recyclerview.widget.g gVar = this.b;
                c2505wl.c(gVar);
                c2505wl.q.remove(gVar);
                c2505wl.i();
                break;
            default:
                this.d.setListener(null);
                C2505wl c2505wl2 = this.e;
                androidx.recyclerview.widget.g gVar2 = this.b;
                c2505wl2.c(gVar2);
                c2505wl2.o.remove(gVar2);
                c2505wl2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f2463a) {
            case 0:
                this.e.getClass();
                break;
            default:
                this.e.getClass();
                break;
        }
    }

    public C2115rl(C2505wl c2505wl, androidx.recyclerview.widget.g gVar, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.e = c2505wl;
        this.b = gVar;
        this.c = view;
        this.d = viewPropertyAnimator;
    }
}
