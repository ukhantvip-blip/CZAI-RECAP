package a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: renamed from: a.te0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2264te0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ae0 f2571a;
    public final /* synthetic */ View b;

    public C2264te0(Ae0 ae0, View view) {
        this.f2571a = ae0;
        this.b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Ae0 ae0 = this.f2571a;
        ae0.f150a.c(1.0f);
        C2420ve0.d(ae0, this.b);
    }
}
