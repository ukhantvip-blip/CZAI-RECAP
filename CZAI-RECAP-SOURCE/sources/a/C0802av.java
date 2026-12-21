package a;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: a.av, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0802av extends AbstractC0450Pi implements InterfaceC0531Sl {
    public final Handler b;
    public final String c;
    public final boolean d;
    public final C0802av e;

    public C0802av(Handler handler, String str, boolean z) {
        this.b = handler;
        this.c = str;
        this.d = z;
        this.e = z ? this : new C0802av(handler, str, true);
    }

    @Override // a.AbstractC0450Pi
    public final void F(InterfaceC0372Mi interfaceC0372Mi, Runnable runnable) {
        if (this.b.post(runnable)) {
            return;
        }
        I(interfaceC0372Mi, runnable);
    }

    @Override // a.AbstractC0450Pi
    public final boolean H() {
        return (this.d && AbstractC0155Dy.n(Looper.myLooper(), this.b.getLooper())) ? false : true;
    }

    public final void I(InterfaceC0372Mi interfaceC0372Mi, Runnable runnable) {
        AbstractC2438vw.E(interfaceC0372Mi, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        AbstractC0351Lm.b.F(interfaceC0372Mi, runnable);
    }

    @Override // a.InterfaceC0531Sl
    public final InterfaceC0558Tm c(long j, final Runnable runnable, InterfaceC0372Mi interfaceC0372Mi) {
        if (this.b.postDelayed(runnable, AbstractC2205sx.w(j, 4611686018427387903L))) {
            return new InterfaceC0558Tm() { // from class: a.Zu
                @Override // a.InterfaceC0558Tm
                public final void dispose() {
                    this.f1520a.b.removeCallbacks(runnable);
                }
            };
        }
        I(interfaceC0372Mi, runnable);
        return C0917cL.f1659a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0802av) {
            C0802av c0802av = (C0802av) obj;
            if (c0802av.b == this.b && c0802av.d == this.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.b) ^ (this.d ? 1231 : 1237);
    }

    @Override // a.InterfaceC0531Sl
    public final void k(long j, C1094ed c1094ed) {
        RunnableC1969pu runnableC1969pu = new RunnableC1969pu(c1094ed, 2, this);
        if (this.b.postDelayed(runnableC1969pu, AbstractC2205sx.w(j, 4611686018427387903L))) {
            c1094ed.l(new C2063r5(this, 17, runnableC1969pu));
        } else {
            I(c1094ed.e, runnableC1969pu);
        }
    }

    @Override // a.AbstractC0450Pi
    public final String toString() {
        C0802av c0802av;
        String str;
        C0194Fl c0194Fl = AbstractC0351Lm.f730a;
        C0802av c0802av2 = MF.f758a;
        if (this == c0802av2) {
            str = "Dispatchers.Main";
        } else {
            try {
                c0802av = c0802av2.e;
            } catch (UnsupportedOperationException unused) {
                c0802av = null;
            }
            str = this == c0802av ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.c;
        if (string == null) {
            string = this.b.toString();
        }
        return this.d ? AbstractC2146s70.k(string, ".immediate") : string;
    }

    public C0802av(Handler handler) {
        this(handler, null, false);
    }
}
