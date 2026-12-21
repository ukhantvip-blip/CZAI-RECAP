package a;

import androidx.media3.common.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public abstract class G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public H0[] f433a;
    public int b;
    public int c;
    public E50 d;

    public final H0 c() {
        H0 h0E;
        E50 e50;
        synchronized (this) {
            try {
                H0[] h0ArrF = this.f433a;
                if (h0ArrF == null) {
                    h0ArrF = f();
                    this.f433a = h0ArrF;
                } else if (this.b >= h0ArrF.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(h0ArrF, h0ArrF.length * 2);
                    AbstractC0155Dy.t(objArrCopyOf, "copyOf(...)");
                    this.f433a = (H0[]) objArrCopyOf;
                    h0ArrF = (H0[]) objArrCopyOf;
                }
                int i = this.c;
                do {
                    h0E = h0ArrF[i];
                    if (h0E == null) {
                        h0E = e();
                        h0ArrF[i] = h0E;
                    }
                    i++;
                    if (i >= h0ArrF.length) {
                        i = 0;
                    }
                } while (!h0E.a(this));
                this.c = i;
                this.b++;
                e50 = this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (e50 != null) {
            e50.v(1);
        }
        return h0E;
    }

    public abstract H0 e();

    public abstract H0[] f();

    public final void g(H0 h0) {
        E50 e50;
        int i;
        InterfaceC1567ki[] interfaceC1567kiArrB;
        synchronized (this) {
            try {
                int i2 = this.b - 1;
                this.b = i2;
                e50 = this.d;
                if (i2 == 0) {
                    this.c = 0;
                }
                AbstractC0155Dy.s(h0, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                interfaceC1567kiArrB = h0.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC1567ki interfaceC1567ki : interfaceC1567kiArrB) {
            if (interfaceC1567ki != null) {
                interfaceC1567ki.resumeWith(C2258tb0.f2566a);
            }
        }
        if (e50 != null) {
            e50.v(-1);
        }
    }

    public final E50 h() {
        E50 e50;
        synchronized (this) {
            e50 = this.d;
            if (e50 == null) {
                int i = this.b;
                e50 = new E50(1, Log.LOG_LEVEL_OFF, EnumC1326hc.b);
                e50.d(Integer.valueOf(i));
                this.d = e50;
            }
        }
        return e50;
    }
}
