package a;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class BM {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f189a;
    public final V8 b = new V8();
    public AbstractC2163sM c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public BM(Runnable runnable) {
        this.f189a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            this.d = i >= 34 ? C2553xM.f2780a.a(new C2241tM(this, 0), new C2241tM(this, 1), new C2319uM(this, 0), new C2319uM(this, 1)) : C2397vM.f2667a.a(new C2319uM(this, 2));
        }
    }

    public final void a(ZD zd, AbstractC2163sM abstractC2163sM) {
        AbstractC0155Dy.u(zd, "owner");
        AbstractC0155Dy.u(abstractC2163sM, "onBackPressedCallback");
        SD lifecycle = zd.getLifecycle();
        if (((C0832bE) lifecycle).d == RD.f1036a) {
            return;
        }
        abstractC2163sM.b.add(new C2631yM(this, lifecycle, abstractC2163sM));
        e();
        abstractC2163sM.c = new AM(0, this, BM.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0);
    }

    public final void b() {
        Object objPrevious;
        if (this.c == null) {
            V8 v8 = this.b;
            ListIterator<E> listIterator = v8.listIterator(v8.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((AbstractC2163sM) objPrevious).f2495a);
        }
        this.c = null;
    }

    public final void c() {
        Object objPrevious;
        AbstractC2163sM abstractC2163sM = this.c;
        if (abstractC2163sM == null) {
            V8 v8 = this.b;
            ListIterator<E> listIterator = v8.listIterator(v8.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((AbstractC2163sM) objPrevious).f2495a);
            abstractC2163sM = (AbstractC2163sM) objPrevious;
        }
        this.c = null;
        if (abstractC2163sM != null) {
            abstractC2163sM.a();
            return;
        }
        Runnable runnable = this.f189a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void d(boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        OnBackInvokedCallback onBackInvokedCallback = this.d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        C2397vM c2397vM = C2397vM.f2667a;
        if (z && !this.f) {
            c2397vM.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f = true;
        } else {
            if (z || !this.f) {
                return;
            }
            c2397vM.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void e() {
        boolean z = this.g;
        V8 v8 = this.b;
        boolean z2 = false;
        if (!(v8 instanceof Collection) || !v8.isEmpty()) {
            Iterator<E> it = v8.iterator();
            while (it.hasNext()) {
                if (((AbstractC2163sM) it.next()).f2495a) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        d(z2);
    }
}
